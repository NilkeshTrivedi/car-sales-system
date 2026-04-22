package com.carsales.util;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/car_sales_db";
    private static final String user = "root";
    private static final String password = "password";

    public static Connection getConnection(){
        Connection conn = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        }catch(ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return conn;
    }
    public static void main(String[] args) {
        try(Connection conn = getConnection()){
            if(conn != null){
                System.out.println("Database Connected");
            }else{
                System.out.println("Failed to Connect Database");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
