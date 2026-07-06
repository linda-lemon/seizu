package dao;

import model.Author;
import model.Manga;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO extends BaseDAO{

    public List<Author> getAuthorsForManga(int mangaId) throws Exception {
        String sql = """
                SELECT a.author_id, a.first_name, a.last_name
                FROM authors a
                JOIN manga_authors ma ON a.author_id = ma.author_id
                WHERE ma.manga_id = ?
                """;

        List<Author> authors = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, mangaId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    authors.add(mapRow(rs)); //return author details
                }
            }
        }
        return authors;
    }

    public List<Author> getAllAuthors() throws Exception {

        String sql = """
                SELECT *
                FROM authors
                ORDER BY last_name, first_name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Author> authors = new ArrayList<>();

            while (rs.next()) {
                authors.add(mapRow(rs));
            } //catch statement?

            return authors;
        }
    }

    public Author getAuthorById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM authors
                WHERE author_id = ? -- prepared statement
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

    // search author by name
    public List<Author> searchAuthors(String query) throws Exception {

        String sql = """
                SELECT *
                FROM authors
                WHERE first_name LIKE ?
                   OR last_name LIKE ?
                ORDER BY last_name
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + query + "%";

            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {

                List<Author> results = new ArrayList<>();

                while (rs.next()) {
                    results.add(mapRow(rs));
                }

                return results;
            }
        }
    }

    //helper methods
    private Author mapRow(ResultSet rs) throws SQLException {
        return new Author(
                rs.getInt("author_id"),
                rs.getString("first_name"),
                rs.getString("last_name")
        );
    }
}
