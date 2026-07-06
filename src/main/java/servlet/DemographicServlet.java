package servlet;

import model.Demographic;
import dao.DemographicDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * TODO This class is simply a duplicate of AuthorServlet. Consider abstracting to parent structure in future.
 */
@WebServlet("/api/demographics/*")
public class DemographicServlet extends BaseServlet {
    private final DemographicDAO demographicDAO = new DemographicDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupJson(response);

        try {
            String path = request.getPathInfo();

            // /api/demographics or /api/demographics?q=...
            if (path == null || "/".equals(path)) {
                handleSearch(request, response);
                return;
            }

            String[] parts = path.split("/");

            // /api/demographics/{id}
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
        Demographic demographic = demographicDAO.getDemographicById(id);
        writeJson(response, demographic);
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String query = request.getParameter("q");

        if (query != null && !query.isBlank()) { // search demographic
            writeJson(response, demographicDAO.searchDemographics(query));
            return;
        }

        writeJson(response, demographicDAO.getAllDemographics()); // if not, retrieve all demographics
    }
}
