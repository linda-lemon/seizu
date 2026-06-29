package dao;

import model.Author;
import util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    public List<Author> getAuthorsForManga(int mangaId) throws Exception {
        String sql = """
                SELECT a.author_id, a.first_name, a.last_name
                FROM authors a
                JOIN manga_authors ma ON a.author_id = ma.author_id
                WHERE ma.manga_id = ?
                """;

        List<Author> authors = new ArrayList<>();

        try (Connection conn = Database.connect();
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

    //helper methods
    private Author mapRow(ResultSet rs) throws SQLException {
        return new Author(
                rs.getInt("author_id"),
                rs.getString("first_name"),
                rs.getString("last_name")

        );
    }
}
