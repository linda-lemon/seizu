package util;

import org.apache.commons.csv.*;
import com.google.gson.*;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Importer {

     static void main(String[] args) throws Exception {

        Connection conn = Database.connect();
        conn.setAutoCommit(false); // transactions??

         // --- PREPARED STATEMENTS ---
        // --- manga insert ---
        String mangaSql =
                "INSERT OR IGNORE INTO manga(manga_id, title, title_english, title_japanese, start_date, end_date, type, score, scored_by, status, chapters, volumes, " +
                        "synopsis, background, main_picture) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement mangaPs = conn.prepareStatement(mangaSql);

        // --- authors insert ---
        String authorSql =
                "INSERT OR IGNORE INTO authors(author_id, first_name, last_name) VALUES (?, ?, ?)";

        PreparedStatement authorPs = conn.prepareStatement(authorSql);

        String linkSql =
                "INSERT OR IGNORE INTO manga_authors(manga_id, author_id, role) VALUES (?, ?, ?)";

        PreparedStatement linkPs = conn.prepareStatement(linkSql);

         // --- serialisation insert ---
         String serialSql = "INSERT OR IGNORE INTO serialisations(name) VALUES (?)";
         PreparedStatement serialPs = conn.prepareStatement(serialSql);

         String findSerialSql = "SELECT serial_id FROM serialisations WHERE name = ?";
         PreparedStatement findSerialPs = conn.prepareStatement(findSerialSql);

         String linkSerialSql =
                 "INSERT OR IGNORE INTO manga_serialisations(manga_id, serial_id) VALUES (?, ?)";
         PreparedStatement linkSerialPs = conn.prepareStatement(linkSerialSql);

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

        // --- demographics insert ---
        String demographicSql = "INSERT OR IGNORE INTO demographics(name) VALUES (?)";
        PreparedStatement demographicPs = conn.prepareStatement(demographicSql);

        String findDemographicSql = "SELECT demographic_id FROM demographics WHERE name = ?";
        PreparedStatement findDemographicPs = conn.prepareStatement(findDemographicSql);

        String linkDemographicSql =
                "INSERT OR IGNORE INTO manga_demographics(manga_id, demographic_id) VALUES (?, ?)";
        PreparedStatement linkDemographicPs = conn.prepareStatement(linkDemographicSql);

        // ---------------------------------------------------------------------------------

        Reader reader = Files.newBufferedReader(Paths.get("D:\\ASUS\\Programming\\IntelliJ IDEA Projects\\MangaProject\\src\\data\\manga.csv"));

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build();

        CSVParser parser = new CSVParser(reader, format);

        for (CSVRecord record : parser) {

            // filter data
            if (record.get("sfw").equalsIgnoreCase("false")) {
                continue;
            }
            // --- INSERT MANGA ---
            int mangaId = Integer.parseInt(record.get("manga_id"));

            mangaPs.setInt(1, mangaId);
            mangaPs.setString(2, record.get("title"));
            mangaPs.setString(3, record.get("title_english"));
            mangaPs.setString(4, record.get("title_japanese"));
            mangaPs.setString(5, record.get("start_date"));
            mangaPs.setString(6, record.get("end_date"));
            mangaPs.setString(7, record.get("type"));
            mangaPs.setDouble(8, parseDoubleSafe(record.get("score")));
            mangaPs.setInt(9, parseIntSafe(record.get("scored_by")));
            mangaPs.setString(10, record.get("status"));
            mangaPs.setInt(11, parseIntSafe(record.get("chapters")));
            mangaPs.setInt(12, parseIntSafe(record.get("volumes")));
            mangaPs.setString(13, record.get("synopsis"));
            mangaPs.setString(14, record.get("background"));
            mangaPs.setString(15, record.get("main_picture"));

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

                    // add to manga_authors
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

                        // 3. add to manga_genres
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

                            // 3. add to manga_themes
                            linkThemePs.setInt(1, mangaId);
                            linkThemePs.setInt(2, themeId);
                            linkThemePs.executeUpdate();
                        }
                    }
                }
            }

            // --- DEMOGRAPHICS ---
            String rawDemographics = record.get("demographics");

            if (rawDemographics != null && !rawDemographics.isBlank()) {

                List<String> demographics = parseStringList(rawDemographics);

                for (String demographic : demographics) {

                    // 1. insert demographic if not exists
                    demographicPs.setString(1, demographic);
                    demographicPs.executeUpdate();

                    // 2. get demographic_id
                    findDemographicPs.setString(1, demographic);

                    try (ResultSet rs = findDemographicPs.executeQuery()) {

                        if (rs.next()) {
                            int demographicId = rs.getInt("demographic_id");

                            // 3. add the manga_demographics
                            linkDemographicPs.setInt(1, mangaId);
                            linkDemographicPs.setInt(2, demographicId);
                            linkDemographicPs.executeUpdate();
                        }
                    }
                }
            }

            // --- SERIALISATIONS ---
            String rawSerials = record.get("serializations");

            if (rawSerials != null && !rawSerials.isBlank()) {

                List<String> serials = parseStringList(rawSerials);

                for (String serial : serials) {

                    // 1. insert serialisation if not exists
                    serialPs.setString(1, serial);
                    serialPs.executeUpdate();

                    // 2. get serial_id
                    findSerialPs.setString(1, serial);

                    try (ResultSet rs = findSerialPs.executeQuery()) {

                        if (rs.next()) {
                            int serialId = rs.getInt("serial_id");

                            // 3. add the manga_serialisations
                            linkSerialPs.setInt(1, mangaId);
                            linkSerialPs.setInt(2, serialId);
                            linkSerialPs.executeUpdate();
                        }
                    }
                }
            }
        }

        conn.commit();

        System.out.println("Import complete!");

    }

    // --- Helper methods ---

    /**
     * Converts string input into int.
     * Stores unavailable dates as NULL.
     * @param value String input
     * @return integer value
     */
    private static int parseIntSafe(String value) {
        if (value == null || value.isEmpty()) return 0;
        return Integer.parseInt(value);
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
