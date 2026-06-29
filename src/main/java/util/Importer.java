package util;

import org.apache.commons.csv.*;
import com.google.gson.*;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Importer {

    public static void main(String[] args) throws Exception {

        Connection conn = Database.connect();
        conn.setAutoCommit(false); // transactions??

        // --- manga insert ---
        String mangaSql =
                "INSERT OR IGNORE INTO manga(manga_id, title, title_english, title_japanese, type, score, scored_by, status, chapters, volumes, " +
                        "synopsis, background, main_picture) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement mangaPs = conn.prepareStatement(mangaSql);

        // --- authors insert ---
        String authorSql =
                "INSERT OR IGNORE INTO authors(author_id, first_name, last_name) VALUES (?, ?, ?)";

        PreparedStatement authorPs = conn.prepareStatement(authorSql);

        // --- manga_authors insert ---
        String linkSql =
                "INSERT OR IGNORE INTO manga_authors(manga_id, author_id, role) VALUES (?, ?, ?)";

        PreparedStatement linkPs = conn.prepareStatement(linkSql);

        // --- genre insert ---
        String genreSql = "INSERT OR IGNORE INTO genres(name) VALUES (?)";
        PreparedStatement genrePs = conn.prepareStatement(genreSql);

        String findGenreSql = "SELECT genre_id FROM genres WHERE name = ?";
        PreparedStatement findGenrePs = conn.prepareStatement(findGenreSql);

        String linkGenreSql =
                "INSERT OR IGNORE INTO manga_genres(manga_id, genre_id) VALUES (?, ?)";
        PreparedStatement linkGenrePs = conn.prepareStatement(linkGenreSql);

        // --- themes insert ---
        String themeSql = "INSERT OR IGNORE INTO themes(name) VALUES (?)";
        PreparedStatement themePs = conn.prepareStatement(themeSql);

        String findThemeSql = "SELECT theme_id FROM themes WHERE name = ?";
        PreparedStatement findThemePs = conn.prepareStatement(findThemeSql);

        String linkThemeSql =
                "INSERT OR IGNORE INTO manga_themes(manga_id, theme_id) VALUES (?, ?)";
        PreparedStatement linkThemePs = conn.prepareStatement(linkThemeSql);

        // ---------------------------------------------------------------------------------

        Reader reader = Files.newBufferedReader(Paths.get("D:\\ASUS\\Programming\\IntelliJ IDEA Projects\\MangaProject\\src\\data\\manga.csv"));

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build();

        CSVParser parser = new CSVParser(reader, format);

        for (CSVRecord record : parser) {

            // --- FILTER SFW ---
            if (record.get("sfw").equalsIgnoreCase("false")) {
                continue;
            }
            // --- INSERT MANGA ---
            int mangaId = Integer.parseInt(record.get("manga_id"));

            mangaPs.setInt(1, mangaId);
            mangaPs.setString(2, record.get("title"));
            mangaPs.setString(3, record.get("title_english"));
            mangaPs.setString(4, record.get("title_japanese"));
            mangaPs.setString(5, record.get("type"));
            mangaPs.setDouble(6, parseDoubleSafe(record.get("score")));
            mangaPs.setInt(7, parseIntSafe(record.get("scored_by")));
            mangaPs.setString(8, record.get("status"));
            mangaPs.setInt(9, parseIntSafe(record.get("chapters")));
            mangaPs.setInt(10, parseIntSafe(record.get("volumes")));
            mangaPs.setString(11, record.get("synopsis"));
            mangaPs.setString(12, record.get("background"));
            mangaPs.setString(13, record.get("main_picture"));

            mangaPs.executeUpdate();

            // --- PARSE AUTHORS ---
            String rawAuthors = record.get("authors");

            if (rawAuthors != null && !rawAuthors.isBlank()) { // if author exists

                JsonArray authors = JsonParser.parseString(rawAuthors).getAsJsonArray(); //authors column is already valid JSON!

                for (JsonElement element : authors) {

                    JsonObject author = element.getAsJsonObject();

                    int authorId = author.get("id").getAsInt();

                    String firstName = author.get("first_name").isJsonNull() // why isJsonNull?
                            ? ""
                            : author.get("first_name").getAsString();

                    String lastName = author.get("last_name").isJsonNull()
                            ? ""
                            : author.get("last_name").getAsString();

                    String role = author.get("role").isJsonNull()
                            ? ""
                            : author.get("role").getAsString();

                    authorPs.setInt(1, authorId);
                    authorPs.setString(2, firstName);
                    authorPs.setString(3, lastName);
                    authorPs.executeUpdate();

                    linkPs.setInt(1, mangaId);
                    linkPs.setInt(2, authorId);
                    linkPs.setString(3, role);
                    linkPs.executeUpdate();
                }
            }

            // --- GENRES ---
            String rawGenres = record.get("genres");

            if (rawGenres != null && !rawGenres.isBlank()) {

                List<String> genres = parseStringList(rawGenres);

                for (String genre : genres) {

                    // 1. insert genre if not exists
                    genrePs.setString(1, genre);
                    genrePs.executeUpdate();

                    // 2. get genre_id
                    findGenrePs.setString(1, genre);
                    ResultSet rs = findGenrePs.executeQuery();

                    if (rs.next()) {
                        int genreId = rs.getInt("genre_id");

                        // 3. link table
                        linkGenrePs.setInt(1, mangaId);
                        linkGenrePs.setInt(2, genreId);
                        linkGenrePs.executeUpdate();
                    }
                }
            }

            // --- THEMES ---
            String rawThemes = record.get("themes");

            if (rawThemes != null && !rawThemes.isBlank()) {

                List<String> themes = parseStringList(rawThemes);

                for (String theme : themes) {

                    // 1. insert theme if not exists
                    themePs.setString(1, theme);
                    themePs.executeUpdate();

                    // 2. get theme_id
                    findThemePs.setString(1, theme);

                    try (ResultSet rs = findThemePs.executeQuery()) {

                        if (rs.next()) {
                            int themeId = rs.getInt("theme_id");

                            // 3. link table
                            linkThemePs.setInt(1, mangaId);
                            linkThemePs.setInt(2, themeId);
                            linkThemePs.executeUpdate();
                        }
                    }
                }
            }
        }

        conn.commit();

        System.out.println("Import complete!");

    }

    // --- Helper methods ---
    private static int parseIntSafe(String v) {
        if (v == null || v.isEmpty()) return 0;
        return Integer.parseInt(v);
    }

    private static double parseDoubleSafe(String v) {
        if (v == null || v.isEmpty()) return 0.0;
        return Double.parseDouble(v);
    }

    private static List<String> parseStringList(String raw) {

        raw = raw.substring(1, raw.length() - 1);

        String[] parts = raw.split(",");

        List<String> result = new ArrayList<>();

        for (String p : parts) {
            p = p.trim().replace("'", "");
            if (!p.isEmpty()) {
                result.add(p);
            }
        }

        return result;
    }
}
