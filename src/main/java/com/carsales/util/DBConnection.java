package com.carsales.util;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/car_sales_db";
        String user = "root";
        String password = "password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to Database");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
