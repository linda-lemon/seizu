package servlet;

import dao.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.Manga;
import model.MangaSearchCriteria;
import model.MatchMode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * In the REST API structure, servlets are classified by resource. This servlet handles all requests starting with
 * /api/manga, inspecting them and calling the respective DAO method.
 */

@WebServlet("/api/manga/*") // handles all requests starting with /api/manga
public class MangaServlet extends BaseServlet {

    // initialise DAOs
    private final MangaDAO mangaDAO = new MangaDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final GenreDAO genreDAO = new GenreDAO();
    private final ThemeDAO themeDAO = new ThemeDAO();
    private final DemographicDAO demographicDAO = new DemographicDAO();
    private final SerialisationDAO serialisationDAO = new SerialisationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupJson(response);

        try {
            String path = request.getPathInfo();

            // Instead of nested if-else, this is a guard/ early-return clause which exits
            // the method immediately after evaluating to true.

            // retrieve random manga
            if ("/random".equals(path)) {
                handleRandom(response);
                return;
            }

            // search manga
            if (path == null || "/".equals(path)) {
                handleSearch(request, response);
                return;
            }

            // retrieve by ID and/or related resources

            String[] parts = path.split("/"); //split path

            switch (parts.length) {
                case 2:  // manga/id = 2 parts. Requested manga info directly.
                    handleById(response, parts);
                    return;
                case 3:  // manga/id/genre = 3 parts. Requested related resource.
                    handleRelatedResource(response, parts);
                    return;
                default: // unknown request
                    writeError(response, response.getStatus(), "Endpoint not found");
            }

        } catch (Exception exception) {
            writeError(response,
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR, //safer error response if status=0 / unset
                    exception.getMessage());
        }
    }

    // --- Helper methods to move routing complexity out of doGet() ---

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws Exception {

        MangaSearchCriteria criteria = buildCriteria(request);

        // TODO Make sure this always returns something - empty list, but not null?
        List<Manga> results = mangaDAO.search(criteria);

        writeJson(response, results);
    }

    private void handleRandom(HttpServletResponse response) throws Exception {

        Manga manga = mangaDAO.getRandomManga();

        writeJson(response, manga);
    }

    private void handleById(HttpServletResponse response, String[] parts) throws Exception {
        int id = parseInt(parts[1]); //second part of the path

        Manga manga = mangaDAO.getMangaById(id);

        writeJson(response, manga);
    }

    private void handleRelatedResource(HttpServletResponse response, String[] parts) throws Exception {
        int mangaId = parseInt(parts[1]); // parse ID

        switch (parts[2]) { // handle resource part

            case "authors":
                writeJson(response, authorDAO.getAuthorsForManga(mangaId));
                return;

            case "genres":
                writeJson(response, genreDAO.getGenresForManga(mangaId));
                return;

            case "themes":
                writeJson(response, themeDAO.getThemesForManga(mangaId));
                return;

            case "demographics":
                writeJson(response, demographicDAO.getDemographicsForManga(mangaId));
                return;

            case "serialisation":
                writeJson(response, serialisationDAO.getSerialisationsForManga(mangaId));
                return;

            default:
                throw new IllegalArgumentException(
                        "Unknown related resource: " + parts[2]);
        }
    }

    private MangaSearchCriteria buildCriteria(HttpServletRequest request) {

        MangaSearchCriteria criteria = new MangaSearchCriteria();

        criteria.setTitle(request.getParameter("q"));

        String[] authors = request.getParameterValues("author");

        //debug
        System.out.println("MangaServlet: " + Arrays.toString(request.getParameterValues("genre")));


        criteria.setAuthorIds(parseListOfInt(authors));

        criteria.setType(request.getParameter("type"));

        // TODO use ranges
        criteria.setStartDate(request.getParameter("start_date"));
        criteria.setEndDate(request.getParameter("end_date"));
        criteria.setScore(parseDouble(request.getParameter("score")));

        String[] genres = request.getParameterValues("genre");
        criteria.setGenreIds(parseListOfInt(genres));


        String[] themes = request.getParameterValues("theme");
        criteria.setThemeIds(parseListOfInt(themes));

        String[] demographics = request.getParameterValues("demographic");
        criteria.setDemographicIds(parseListOfInt(demographics));

        String[] serialisations = request.getParameterValues("serialisation");
        criteria.setSerialisationId(parseListOfInt(serialisations));

        String mode = request.getParameter("match");
        if (mode != null && mode.equalsIgnoreCase("all")) {
            criteria.setMatchMode(MatchMode.ALL); //override default ANY mode
        }

        criteria.setPage(
                parseIntOrDefault(request.getParameter("page"), 1));
        criteria.setPageSize(
                parseIntOrDefault(request.getParameter("pageSize"), 21));

        return criteria;
    }

    // FIXME Consider moving up to BaseServlet, but only Manga has a Double attribute...
    private Double parseDouble(String value) {
        return (value == null || value.isBlank()) ? null : Double.parseDouble(value);
    }

    private List<Integer> parseListOfInt(String[] values) {
        try {
            List<Integer> result = new ArrayList<>();

            if (values != null) { //prevent null error
                for (String value : values) {
                    result.add(Integer.parseInt(value));
                }
            }
            return result;

        } catch (Exception exception) {
            return null;
        }

    }

    // Parse integer or resort to default if not provided
    private int parseIntOrDefault(String value, int defaultValue) {
        return (value == null || value.isBlank())
                ? defaultValue
                : Integer.parseInt(value);
    }
}