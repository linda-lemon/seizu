package dao;

import model.Demographic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DemographicDAO extends BaseDAO{

    public List<Demographic> getDemographicsForManga(int mangaId) throws Exception {
        String sql = """
                SELECT d.*
                FROM demographics d
                JOIN manga_demographics md ON md.demographic_id = d.demographic_id
                WHERE md.manga_id = ?
                """;
        List<Demographic> results = new ArrayList<>();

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
    private Demographic mapRow(ResultSet rs) throws SQLException {
        return new Demographic(
                rs.getInt("demographic_id"),
                rs.getString("name")
        );
    }
}