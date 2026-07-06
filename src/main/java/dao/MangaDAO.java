package dao;

import model.Manga;
import model.MangaSearchCriteria;

import model.MatchMode;
import util.Database;
import util.QueryBuilder;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * A Data Access Object forms part of the DAL (Data Access Layer) and is responsible for all communication with the database;
 * it contains SQL.
 * Servlets will call these DAO methods.
 */

public class MangaDAO extends BaseDAO {

    public Manga getRandomManga() throws Exception {
        String sql = """
                SELECT *
                FROM manga
                ORDER BY RANDOM()
                LIMIT 1 -- select 1 random manga
                """;

        try (Connection conn = getConnection(); //try-with-resources
             PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                return null; // no manga found
            }
            return mapRow(rs); //return manga details
        }
    }

    public Manga getMangaById(int id) throws Exception {

        String sql = """
                SELECT *
                FROM manga
                WHERE manga_id = ? -- prepared statement
                """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null; // no manga found
                }

                return mapRow(rs);
            }
        }
    }

    // ALL SEARCH METHODS

    public List<Manga> search(MangaSearchCriteria criteria) throws Exception {

        // Boolean specifying if the request contained a search for this attribute.
        boolean joinAuthors = criteria.getAuthorIds() != null && !criteria.getAuthorIds().isEmpty();
        boolean joinGenres = criteria.getGenreIds() != null && !criteria.getGenreIds().isEmpty();
        boolean joinThemes = criteria.getThemeIds() != null && !criteria.getThemeIds().isEmpty();
        boolean joinDemographic = criteria.getDemographicIds() != null && !criteria.getDemographicIds().isEmpty();
        boolean joinSerialisation = criteria.getSerialisationId() != null && !criteria.getSerialisationId().isEmpty();

//        // debug
//        System.out.println("Search term: " + criteria.getTitle());

        QueryBuilder queryBuilder = new QueryBuilder()
                .select("DISTINCT m.*")
                .from("manga m")

                // JOIN clauses
                .joinIf(joinAuthors,
                        "JOIN manga_authors ma ON m.manga_id = ma.manga_id")
                .joinIf(joinGenres,
                        "JOIN manga_genres mg ON m.manga_id = mg.manga_id")
                .joinIf(joinThemes,
                        "JOIN manga_themes mt ON m.manga_id = mt.manga_id")
                .joinIf(joinDemographic,
                        "JOIN manga_demographics md ON m.manga_id = md.manga_id")
                .joinIf(joinSerialisation,
                        "JOIN manga_serialisations ms ON m.manga_id = ms.manga_id")

                // WHERE clauses
                .whereIf(criteria.getTitle() != null,
                        "(m.title LIKE ?" +
                                "OR m.title_english LIKE ?" +
                                "OR m.title_japanese LIKE ?)", //added parenthesis for operator precedence
                        "%" + criteria.getTitle() + "%",
                        "%" + criteria.getTitle() + "%",
                        "%" + criteria.getTitle() + "%") // pass in same query into all 3 prepared statements

                .whereIf(criteria.getScore() != null,
                        "m.score >= ?",
                        criteria.getScore())

                .whereIn("ma.author_id", criteria.getAuthorIds())

                .whereIn("mg.genre_id", criteria.getGenreIds()) // WHERE genre_id = ? (prepared statement)

                .whereIn("mt.theme_id", criteria.getThemeIds())

                .whereIn("md.demographic_id", criteria.getDemographicIds())

                .whereIn("ms.serialisation_id", criteria.getSerialisationId())

                .paginate(criteria.getPageSize(), criteria.getOffset());


        if (criteria.getMatchMode() == MatchMode.ALL) {

            queryBuilder.groupBy("m.manga_id");

            queryBuilder.havingIf(joinGenres,
                    "COUNT(DISTINCT mg.genre_id) = ?",
                    criteria.getGenreIds().size());

            queryBuilder.havingIf(
                    joinThemes,
                    "COUNT(DISTINCT mt.theme_id) = ?",
                    criteria.getThemeIds().size());

            queryBuilder.havingIf(
                    joinDemographic,
                    "COUNT(DISTINCT md.demographic_id) = ?",
                    criteria.getDemographicIds().size());

            //TODO This might be redundant because a manga will only have one serialisation?
            queryBuilder.havingIf(
                    joinSerialisation,
                    "COUNT(DISTINCT ms.serialisation_id) = ?",
                    criteria.getSerialisationId().size());
        }

        // debug
        System.out.println("MangaDAO: " + criteria.getGenreIds());
        System.out.println("SQL: " + queryBuilder.buildSql()); // debugging

        try (Connection conn = Database.connect();
             PreparedStatement ps = queryBuilder.build(conn);
             ResultSet rs = ps.executeQuery()) {

            List<Manga> result = new ArrayList<>();

            while (rs.next()) {
                result.add(mapRow(rs));
            }

            return result;
        }
    }

    //helper methods
    private Manga mapRow(ResultSet rs) throws SQLException {
        return new Manga(rs.getInt("manga_id"),
                rs.getString("title"),
                rs.getString("title_english"),
                rs.getString("title_japanese"),
                rs.getString("start_date"),
                rs.getString("end_date"),
                rs.getString("type"),
                rs.getDouble("score"),
                rs.getInt("scored_by"),
                rs.getString("status"),
                rs.getInt("chapters"),
                rs.getInt("volumes"),
                rs.getString("synopsis"),
                rs.getString("background"),
                rs.getString("main_picture"));
    }
}
