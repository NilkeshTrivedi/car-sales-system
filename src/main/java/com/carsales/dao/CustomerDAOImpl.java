package com.carsales.dao;

import com.carsales.model.Customer;
import com.carsales.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public void addCustomer(Customer cust){
        try(Connection conn = DBConnection.getConnection()){
            String sql = "insert into customer (id, name, phone, email) values(?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, cust.getName());
            ps.setString(2, cust.getPhone());
            ps.setString(3, cust.getEmail());

            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
