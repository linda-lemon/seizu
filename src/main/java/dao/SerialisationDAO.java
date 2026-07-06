package dao;

import model.Serialisation;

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

public class SerialisationDAO extends BaseDAO{

    public List<Serialisation> getSerialisationsForManga(int mangaId) throws Exception {
        String sql = """
                SELECT s.*
                FROM serialisations s
                JOIN manga_serialisations ms ON ms.serialisation_id = s.serialisation_id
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

    public List<Serialisation> getAllSerialisations() throws Exception {

        String sql = """
                SELECT *
                FROM serialisations
                ORDER BY name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Serialisation> serialisations = new ArrayList<>();

            while (rs.next()) {
                serialisations.add(mapRow(rs));
            } //catch statement?

            return serialisations;
        }
    }

    public Serialisation getSerialisationById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM serialisations
                WHERE serialisation_id = ? -- prepared statement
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

    // search serialisation by name
    public List<Serialisation> searchSerialisations(String query) throws Exception {

        String sql = """
                SELECT *
                FROM serialisations
                WHERE name LIKE ?
                ORDER BY name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + query + "%";

            ps.setString(1, pattern);

            try (ResultSet rs = ps.executeQuery()) {

                List<Serialisation> results = new ArrayList<>();

                while (rs.next()) {
                    results.add(mapRow(rs));
                }

                return results;
            }
        }
    }

    //helper methods
    private Serialisation mapRow(ResultSet rs) throws SQLException {
        return new Serialisation(
                rs.getInt("serialisation_id"),
                rs.getString("name")
        );
    }
}