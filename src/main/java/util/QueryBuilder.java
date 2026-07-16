package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Assembles a complete SQL string from provided parameters, as well as building the
 * necessary prepared statements. Uses the Builder pattern, which gradually constructs
 * one object when each of its methods are called.
 */

public class QueryBuilder {

    //the clause which follows the SELECT keyword
    private String selectClause = "";
    //the clause which follows the FROM keyword
    private String fromClause = "";
    private final List<String> joins = new ArrayList<>();
    private final List<String> whereClauses = new ArrayList<>();
    private String groupByClause = "";
    private final List<String> havingClauses = new ArrayList<>(); // support multiple HAVING clauses

    private Integer limit;
    private Integer offset;

    private final List<Object> params = new ArrayList<>();

    /**
     * Sets the provided string as the selectClause and returns the object.
     * Both a setter and a getter? >:(
     *
     * @param select provided string
     * @return the QueryBuilder object
     */
    public QueryBuilder select(String select) {
        this.selectClause = select;
        return this;
    }

    // --- FROM ---
    public QueryBuilder from(String from) {
        this.fromClause = from;
        return this;
    }

    // --- JOIN (conditional) ---
    public QueryBuilder joinIf(boolean condition, String joinSql) {
        if (condition) { // if the attribute is specified
            joins.add(joinSql);
        }
        return this;
    }

    /**
     * WHERE clause with following condition.
     *
     * @param condition  Boolean specifying whether column was queried.
     * @param clause     SQL string
     * @param parameters vararg parameter as getTitle() searching both English and Japanese titles.
     * @return the QueryBuilder object
     */
    public QueryBuilder whereIf(boolean condition, String clause, Object... parameters) { //varargs
        if (condition) {
            whereClauses.add(clause);

            for (Object p : parameters) {
                this.params.add(p);
            }
        }

        return this;
    }

    // um... figure out exactly what this method is doing sometime...
    public QueryBuilder whereIn(String column, List<Integer> values) {

        if (values == null || values.isEmpty()) {
            return this;
        }

        //why are we using a stream????
        String placeholders = values.stream()
                .map(v -> "?")
                .collect(java.util.stream.Collectors.joining(", "));

        whereClauses.add(column + " IN (" + placeholders + ")");

        params.addAll(values);

        System.out.println("QueryBuilder: " + params); //debug

        return this;
    }

    public QueryBuilder groupBy(String clause) {
        this.groupByClause = clause;
        return this;
    }

    public QueryBuilder havingIf(boolean condition, String clause, Object... parameters) {

        if (condition) {
            havingClauses.add(clause);

            for (Object p : parameters) {
                params.add(p);
            }
        }

        return this;
    }

    public QueryBuilder paginate(int limit, int offset) {
        this.limit = limit;
        this.offset = offset;
        return this;
    }

//    // --- WHERE without condition ---
//    public QueryBuilder where(String clause, Object param) {
//        whereClauses.add(clause);
//        params.add(param);
//        return this;
//    }

    /**
     * Assemble SQL phrase, by appending the selectClause, fromClause, joins,
     * and whereClauses, in that order.
     * SELECT ...
     * FROM ...
     * JOIN ...
     * WHERE ...
     * GROUP BY ...
     * HAVING ...
     * LIMIT ?
     * OFFSET ?
     *
     * @return A string of assembled SQL
     */
    public String buildSql() {
        StringBuilder sql = new StringBuilder();

        sql.append("SELECT ").append(selectClause).append(" ");
        sql.append("FROM ").append(fromClause).append(" ");

        for (String j : joins) {
            sql.append(j).append(" ");
        }

        // Optional keywords:

        if (!whereClauses.isEmpty()) {
            sql.append("WHERE ");
            sql.append(String.join(" AND ", whereClauses));
        }

        if (!groupByClause.isEmpty()) {
            sql.append(" GROUP BY ").append(groupByClause);
        }

        if (!havingClauses.isEmpty()) {
            sql.append(" HAVING ");
            sql.append(String.join(" AND ", havingClauses));
        }

        if (limit != null) {
            sql.append(" LIMIT ?");
        }

        if (offset != null) {
            sql.append(" OFFSET ?");
        }

        return sql.toString();
    }

    // --- Build PreparedStatement ---
    public PreparedStatement build(Connection conn) throws SQLException {

        PreparedStatement ps = conn.prepareStatement(buildSql());

        int index = 1;

        // bind WHERE / JOIN params
        for (Object p : params) {
            ps.setObject(index++, p);
        }

        // bind pagination LAST
        if (limit != null) {
            ps.setInt(index++, limit);
        }

        if (offset != null) {
            ps.setInt(index++, offset);
        }

        return ps;
    }
}