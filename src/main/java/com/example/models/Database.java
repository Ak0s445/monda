package com.example.models;

import java.sql.Connection;

public interface Database {
    public Connection connect(); // kapcsolatot létrehozni az adatbázissal, és visszaadni egy Connection objektumot.
    public void close(Connection con);


}
