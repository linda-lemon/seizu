package dao;

import model.Manga;
import util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * A Data Access Object forms part of the DAL (Data Access Layer) and is responsible for all communication with the database;
 * it contains SQL.
 * Servlets will call these DAO methods.
 */

public class MangaDAO extends BaseDAO {

    public Manga getRandomManga() throws SQLException {
        String sql = """
                SELECT *
                FROM manga
                ORDER BY RANDOM()
                LIMIT 1 -- select 1 random manga
                """;

        try (Connection conn = getConnection(); //try-with-resources
             PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                return null; // no manga found
            }
            return mapRow(rs); //return manga details
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Manga getMangaById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM manga
                WHERE manga_id = ? -- prepared statement
                """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    return null; // no manga found
                }

                return mapRow(rs);
            }
        }
    }

    public List<Manga> searchByTitle(String query) throws Exception {
        String sql = """
                SELECT *
                FROM manga
                WHERE title LIKE ?
                OR title_english LIKE ? -- search all titles
                OR title_japanese LIKE ?
                LIMIT 50 -- limit to 50 results
                """;

        List<Manga> results = new ArrayList<>(); // store search result

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            String queryPattern = "%" + query + "%"; //wildcards
            ps.setString(1, queryPattern);
            ps.setString(2, queryPattern);
            ps.setString(3, queryPattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }

        }
        return results;
    }

    /**
     * Returns all mangas paired with a provided genre ID.
     *
     * @param genreId The ID of the genre
     * @return a list of a Manga objects
     * @throws Exception
     */
    public List<Manga> getByGenre(int genreId) throws Exception {
        String sql = """
                SELECT m.*
                FROM manga m
                JOIN manga_genres mg ON m.manga_id = mg.manga_id
                WHERE mg.genre_id = ?
                LIMIT 50
                """;
        List<Manga> results = new ArrayList<>(); // store search result

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, genreId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }

        }
        return results;
    }

    /**
     * Returns all mangas paired with a provided theme ID.
     *
     * @param themeId the ID of the theme
     * @return a list of Manga objects
     * @throws Exception
     */
    public List<Manga> getByTheme(int themeId) throws Exception {
        String sql = """
                SELECT m.*
                FROM manga m
                JOIN manga_themes mt ON m.manga_id = mt.manga_id
                WHERE mt.theme_id = ?
                LIMIT 50
                """;
        List<Manga> results = new ArrayList<>(); // store search result

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, themeId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }

        }
        return results;
    }

    public List<Manga> getByAuthor(int authorId) throws Exception {
        String sql = """
                SELECT m.*
                FROM manga m
                JOIN manga_authors ma ON m.manga_id = ma.manga_id
                WHERE ma.author_id = ?
                """;
        List<Manga> results = new ArrayList<>(); // store search result

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, authorId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
        }
        return results;
    }

    public List<Manga> getByDemographic(int demographicId) throws Exception {
        String sql = """
                SELECT m.*
                FROM manga m
                JOIN manga_demographics md ON m.manga_id = md.manga_id
                WHERE md.demographic_id = ?
                LIMIT 50
                """;
        List<Manga> results = new ArrayList<>(); // store search result

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, demographicId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
        }
        return results;
    }

    public List<Manga> getBySerialisation(int serialId) throws Exception {
        String sql = """
                SELECT m.*
                FROM manga m
                JOIN manga_serialisations ms ON m.manga_id = ms.manga_id
                WHERE ms.serial_id = ?
                LIMIT 50
                """;
        List<Manga> results = new ArrayList<>(); // store search result

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, serialId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
        }
        return results;
    }

    //helper methods
    private Manga mapRow(ResultSet rs) throws SQLException {
        return new Manga(rs.getInt("manga_id"), rs.getString("title"), rs.getString("title_english"), rs.getString("title_japanese"), rs.getString("start_date"), rs.getString("end_date"), rs.getString("type"), rs.getDouble("score"), rs.getInt("scored_by"), rs.getString("status"), rs.getInt("chapters"), rs.getInt("volumes"), rs.getString("synopsis"), rs.getString("background"), rs.getString("main_picture"));
    }
}
