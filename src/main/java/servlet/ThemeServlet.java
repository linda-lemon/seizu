package servlet;

import model.Theme;
import dao.ThemeDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * TODO This class is simply a duplicate of AuthorServlet. Consider abstracting to parent structure in future.
 */
@WebServlet("/api/themes/*")
public class ThemeServlet extends BaseServlet {
    private final ThemeDAO themeDAO = new ThemeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupJson(response);

        try {
            String path = request.getPathInfo();

            // /api/themes or /api/themes?q=...
            if (path == null || "/".equals(path)) {
                handleSearch(request, response);
                return;
            }

            String[] parts = path.split("/");

            // /api/themes/{id}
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
        Theme theme = themeDAO.getThemeById(id);
        writeJson(response, theme);
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String query = request.getParameter("q");

        if (query != null && !query.isBlank()) { // search theme
            writeJson(response, themeDAO.searchThemes(query));
            return;
        }

        writeJson(response, themeDAO.getAllThemes()); // if not, retrieve all themes
    }
}
