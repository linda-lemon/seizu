package servlet;

import model.Serialisation;
import dao.SerialisationDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * TODO This class is simply a duplicate of AuthorServlet. Consider abstracting to parent structure in future.
 */
@WebServlet("/api/serialisations/*")
public class SerialisationServlet extends BaseServlet {
    private final SerialisationDAO serialisationDAO = new SerialisationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupJson(response);

        try {
            String path = request.getPathInfo();

            // /api/Serialisations or /api/serialisations?q=...
            if (path == null || "/".equals(path)) {
                handleSearch(request, response);
                return;
            }

            String[] parts = path.split("/");

            // /api/serialisations/{id}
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
        Serialisation serialisation = serialisationDAO.getSerialisationById(id);
        writeJson(response, serialisation);
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String query = request.getParameter("q");

        if (query != null && !query.isBlank()) { // search Serialisation
            writeJson(response, serialisationDAO.searchSerialisations(query));
            return;
        }

        writeJson(response, serialisationDAO.getAllSerialisations()); // if not, retrieve all Serialisations
    }
}
