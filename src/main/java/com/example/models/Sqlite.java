package com.example.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Connection – az adatbázis-kapcsolatot jelenti,
//DriverManager – ezzel tudsz csatlakozni az adatbázishoz,
//SQLException – az adatbázis-kezelés közben előforduló hibákat kezeli.

//Ez a kód egy SQLite adatbázis-kapcsolatot hoz létre és bezárhatóvá teszi Java-ban.
public class Sqlite  implements Database{

    @Override
    public Connection connect() {
     try {
        return tryConnect();
     } catch (SQLException e) {
        System.err.println(e.getMessage());
        return null;
     }
    }
    public Connection tryConnect()throws SQLException{
        String url = "jdbc:sqlite:database.sqlite";
       DriverManager.getConnection(url);
       return null;
    }
       
    

    @Override
    public void close(Connection conn) {
        try {
            tryClose(conn);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    private void tryClose(Connection conn) throws SQLException {
        conn.close();
    }
    
    
}
