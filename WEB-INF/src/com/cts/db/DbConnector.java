package com.cts.db;

import java.sql.*;

public class DbConnector {
    Connection con = null;

    public Connection getConnector() {
        try {
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:CTSDB.db");
            System.out.println("Connection established");
            System.out.println("Setting tables Structures");
            Statement st = con.createStatement();
            st.execute("PRAGMA foreign_keys = ON;");
            st.execute("PRAGMA busy_timeout=5000;");
           
            return con;
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
        return con;
    }
}