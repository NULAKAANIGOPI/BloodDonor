package com.buildjars;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyConnection {

    public static Connection myconn() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/blood_donor_db",
                "root",
                "Gopi@965417"
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}