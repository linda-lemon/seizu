package servlet;

import model.Genre;
import dao.GenreDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * TODO This class is simply a duplicate of AuthorServlet. Consider abstracting to parent structure in future.
 */
@WebServlet("/api/genres/*")
public class GenreServlet extends BaseServlet {
    private final GenreDAO genreDAO = new GenreDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupJson(response);

        try {
            String path = request.getPathInfo();

            // /api/genres or /api/genres?q=...
            if (path == null || "/".equals(path)) {
                handleSearch(request, response);
                return;
            }

            String[] parts = path.split("/");

            // /api/genres/{id}
            if (parts.length == 2) {
                handleById(response, parts);
                return;
            }

            writeError(response, response.getStatus(), "Endpoint not found");

        } catch (Exception e) {
            writeError(response, response.getStatus(), e.getMessage());
        }
    }

    private void handleById(HttpServletResponse response, String[] parts) throws Exception {
        Integer id = parseInt(parts[1]); //second part of query
        Genre genre = genreDAO.getGenreById(id);
        writeJson(response, genre);
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String query = request.getParameter("q");

        if (query != null && !query.isBlank()) { // search genre
            writeJson(response, genreDAO.searchGenres(query));
            return;
        }

        writeJson(response, genreDAO.getAllGenres()); // if not, retrieve all genres
    }
}
