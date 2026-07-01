package dao;

import model.Genre;
import util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    //helper methods
    private Genre mapRow(ResultSet rs) throws SQLException {
        return new Genre(
                rs.getInt("genre_id"),
                rs.getString("name")
        );
    }
}
