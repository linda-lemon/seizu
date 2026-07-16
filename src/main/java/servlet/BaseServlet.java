package servlet;

import com.google.gson.Gson;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public abstract class BaseServlet extends HttpServlet {

    protected final Gson gson = new Gson();

    // JSON setup (+ allow React???)
    protected void setupJson(HttpServletResponse response) {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "*");
    }

    // --- Helper methods ---

    /**
     * Write object to JSON.
     *
     * @param response
     * @param data     Type Object because any model could be passed in - including an ArrayList of manga!
     * @throws IOException
     */
    protected void writeJson(HttpServletResponse response, Object data) throws IOException {
        String json = gson.toJson(data);
        response.getWriter().write(json);
    }

    // standard error response
    protected void writeError(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);

        response.getWriter().write(gson.toJson(
                new ErrorResponse(message)
        ));
    }

    //  safe Integer parsing helper
    protected Integer parseInt(String pathSegment) {
        try {
            return Integer.parseInt(pathSegment);
        } catch (Exception e) {
            return null; // why do we need an explicit catch statement and return null?
        }
    }

    // --- simple error DTO --- Why is there an internal class here???
    private static class ErrorResponse {
        String error;

        ErrorResponse(String error) {
            this.error = error;
        }
    }
}