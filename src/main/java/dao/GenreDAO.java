package dao;

import model.Genre;
import model.Genre;
import util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * TODO This class is simply a duplicate of AuthorDAO. Consider abstracting to parent structure in future.
 * (along with corresponding servlets)
 * FIXME temporarily hiding ecchi genre
 */

public class GenreDAO extends BaseDAO{

    public List<Genre> getGenresForManga(int mangaId) throws Exception {
        String sql = """
                SELECT g.*
                FROM genres g
                JOIN manga_genres mg ON mg.genre_id = g.genre_id
                WHERE mg.manga_id = ?
                """;
        List<Genre> results = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, mangaId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
        }
        return results;
    }

    public List<Genre> getAllGenres() throws Exception {

        String sql = """
                SELECT *
                FROM genres
                WHERE genre_id != 63
                ORDER BY name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Genre> genres = new ArrayList<>();

            while (rs.next()) {
                genres.add(mapRow(rs));
            } //catch statement?

            return genres;
        }
    }

    public Genre getGenreById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM genres
                WHERE genre_id != 63 AND genre_id = ? -- prepared statement
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null; // no manga found
                }

                return mapRow(rs);
            }
        }
    }

    // search genre by name
    public List<Genre> searchGenres(String query) throws Exception {

        String sql = """
                SELECT *
                FROM genres
                WHERE genre_id != 63 AND name LIKE ?
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + query + "%";

            ps.setString(1, pattern);

            try (ResultSet rs = ps.executeQuery()) {

                List<Genre> results = new ArrayList<>();

                while (rs.next()) {
                    results.add(mapRow(rs));
                }

                return results;
            }
        }
    }

    //helper methods
    private Genre mapRow(ResultSet rs) throws SQLException {
        return new Genre(
                rs.getInt("genre_id"),
                rs.getString("name")
        );
    }
}
