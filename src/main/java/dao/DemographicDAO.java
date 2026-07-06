package dao;

import model.Demographic;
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

    public List<Demographic> getAllDemographics() throws Exception {

        String sql = """
                SELECT *
                FROM demographics
                ORDER BY name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Demographic> demographics = new ArrayList<>();

            while (rs.next()) {
                demographics.add(mapRow(rs));
            } //catch statement?

            return demographics;
        }
    }

    public Demographic getDemographicById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM demographics
                WHERE demographic_id = ? -- prepared statement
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

    // search demographic by name
    public List<Demographic> searchDemographics(String query) throws Exception {

        String sql = """
                SELECT *
                FROM demographics
                WHERE name LIKE ?
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + query + "%";

            ps.setString(1, pattern);

            try (ResultSet rs = ps.executeQuery()) {

                List<Demographic> results = new ArrayList<>();

                while (rs.next()) {
                    results.add(mapRow(rs));
                }

                return results;
            }
        }
    }

    //helper methods
    private Demographic mapRow(ResultSet rs) throws SQLException {
        return new Demographic(
                rs.getInt("demographic_id"),
                rs.getString("name")
        );
    }
}