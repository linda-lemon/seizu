package util;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Opens a connection to the database.
 */
public class Database {
    private static final String URL = "jdbc:sqlite:D:/ASUS/Programming/IntelliJ IDEA Projects/MangaProject/src/data/manga.db";

    public static Connection connect() throws Exception {
        Class.forName("org.sqlite.JDBC"); //manually register driver with DriverManager
        return DriverManager.getConnection(URL);
    }
}