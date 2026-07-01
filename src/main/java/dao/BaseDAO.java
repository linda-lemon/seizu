package dao;

import util.Database;

import java.sql.Connection;

public abstract class BaseDAO {

    protected Connection getConnection() throws Exception {
        return Database.connect();
    }
}