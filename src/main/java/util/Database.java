package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private static final String URL = "jdbc:sqlite:D:\\ASUS\\Programming\\IntelliJ IDEA Projects\\MangaProject\\src\\data\\manga.db";

    public static Connection connect() throws Exception {
        return DriverManager.getConnection(URL);
    }
}