package dao;

import model.Theme;
import model.Theme;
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
 */

public class ThemeDAO extends BaseDAO{

    public List<Theme> getThemesForManga(int mangaId) throws Exception {
        String sql = """
                SELECT g.*
                FROM themes g
                JOIN manga_themes mg ON mg.theme_id = g.theme_id
                WHERE mg.manga_id = ?
                """;
        List<Theme> results = new ArrayList<>();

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

    public List<Theme> getAllThemes() throws Exception {

        String sql = """
                SELECT *
                FROM themes
                ORDER BY name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Theme> themes = new ArrayList<>();

            while (rs.next()) {
                themes.add(mapRow(rs));
            } //catch statement?

            return themes;
        }
    }

    public Theme getThemeById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM themes
                WHERE theme_id = ? -- prepared statement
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

    // search theme by name
    public List<Theme> searchThemes(String query) throws Exception {

        String sql = """
                SELECT *
                FROM themes
                WHERE name LIKE ?
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + query + "%";

            ps.setString(1, pattern);

            try (ResultSet rs = ps.executeQuery()) {

                List<Theme> results = new ArrayList<>();

                while (rs.next()) {
                    results.add(mapRow(rs));
                }

                return results;
            }
        }
    }

    //helper methods
    private Theme mapRow(ResultSet rs) throws SQLException {
        return new Theme(
                rs.getInt("theme_id"),
                rs.getString("name")
        );
    }
}
