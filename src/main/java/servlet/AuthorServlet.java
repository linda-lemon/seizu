package servlet;

import model.Author;
import dao.AuthorDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/api/authors/*")
public class AuthorServlet extends BaseServlet {
    private final AuthorDAO authorDAO = new AuthorDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupJson(response);

        try {
            String path = request.getPathInfo();

            // /api/authors or /api/authors?q=...
            if (path == null || "/".equals(path)) {
                handleSearch(request, response);
                return;
            }

            String[] parts = path.split("/");

            // /api/authors/{id}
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
        Author author = authorDAO.getAuthorById(id);
        writeJson(response, author);
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String query = request.getParameter("q");

        if (query != null && !query.isBlank()) { // search author
            writeJson(response, authorDAO.searchAuthors(query));
            return;
        }

        writeJson(response, authorDAO.getAllAuthors()); // if not, retrieve all authors
    }
}
