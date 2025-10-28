package com.example.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Connection – az adatbázis-kapcsolatot jelenti,
//DriverManager – ezzel tudsz csatlakozni az adatbázishoz,
//SQLException – az adatbázis-kezelés közben előforduló hibákat kezeli.

//Ez a kód egy SQLite adatbázis-kapcsolatot hoz létre és bezárhatóvá teszi Java-ban.
public class Sqlite  implements Database{

    //Ez azt jelenti, hogy ez az osztály megvalósítja a Database nevű interface-t.
//Vagyis minden Database-ben meghatározott metódust kötelezően implementál (megír).

    @Override
    public Connection connect() {
     try {
        return tryConnect();
     } catch (SQLException e) {
        System.err.println(e.getMessage());
        return null;
     }
    }
//Ez a fő metódus, amit akkor hívsz meg, ha csatlakozni szeretnél az adatbázishoz.
//Meghívja a tryConnect() segédmetódust, ahol a tényleges kapcsolat történik.
//Ha hiba történik (SQLException), akkor kiírja a hibát és null-t ad vissza.



    public Connection tryConnect()throws SQLException{
        String url = "jdbc:sqlite:database.sqlite";
       return DriverManager.getConnection(url);

    }
       //Itt történik a valódi kapcsolat az SQLite adatbázissal.
    

    @Override
    public void close(Connection conn) {
        try {
            tryClose(conn);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    //Ez egy másik „biztonságos” metódus:
    //Meghívja a tryClose() függvényt, ami ténylegesen bezárja a kapcsolatot,



    private void tryClose(Connection conn) throws SQLException {
        conn.close();
    }
    
    //Ez zárja be ténylegesen az adatbázis-kapcsolatot.
    //Ha a conn nem null és nyitva van, akkor bezárja; ha hiba történik, SQLException-t dob.
    
    
}
