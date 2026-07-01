package dao;

import model.Serialisation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SerialisationDAO extends BaseDAO{

    public List<Serialisation> getSerialisationsForManga(int mangaId) throws Exception {
        String sql = """
                SELECT s.*
                FROM serialisations s
                JOIN manga_serialisations ms ON ms.serial_id = s.serial_id
                WHERE ms.manga_id = ?
                """;
        List<Serialisation> results = new ArrayList<>();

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
    private Serialisation mapRow(ResultSet rs) throws SQLException {
        return new Serialisation(
                rs.getInt("serial_id"),
                rs.getString("name")
        );
    }
}