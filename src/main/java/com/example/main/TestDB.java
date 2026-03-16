package com.example.main;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hibernate_db", "root", "yourpassword");
        System.out.println("Connected to MySQL!");
        con.close();
    }
}