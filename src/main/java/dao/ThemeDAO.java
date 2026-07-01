package dao;

import model.Theme;
import util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    //helper methods
    private Theme mapRow(ResultSet rs) throws SQLException {
        return new Theme(
                rs.getInt("theme_id"),
                rs.getString("name")
        );
    }
}
