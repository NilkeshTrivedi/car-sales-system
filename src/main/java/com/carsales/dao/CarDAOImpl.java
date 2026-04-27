package com.carsales.dao;

import com.carsales.model.Car;
import com.carsales.util.DBConnection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class CarDAOImpl implements CarDAO{

    @Override
    public void addCar(Car car){
        try(Connection conn = DBConnection.getConnection()){
            String sql = "INSERT INTO car (brand, model, price, fuel_type, status) values(?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setDouble(3, car.getPrice());
            ps.setString(4, car.getFuelType());
            ps.setString(5, car.getStatus());

            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public Car getCarById(int id) {
        String sql = "SELECT * FROM car where id = ?";
        Car car = null;

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                car = new Car();
                car.setId(rs.getInt("id"));
                car.setBrand(rs.getString("brand"));
                car.setModel(rs.getString("model"));
                car.setPrice(rs.getDouble("price"));
                car.setFuelType(rs.getString("fuel_type"));
                car.setStatus(rs.getString("status"));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return car;
    }

    @Override
    public List<Car> getAllCars() {
        String sql = "select * from car";
        List<Car> list = new ArrayList<>();

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Car car = new Car();
                car.setId(rs.getInt("id"));
                car.setBrand(rs.getString("brand"));
                car.setModel(rs.getString("model"));
                car.setPrice(rs.getDouble("price"));
                car.setFuelType(rs.getString("fuel_type"));
                car.setStatus(rs.getString("status"));

                list.add(car);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean deleteCar(int id) {
        try(Connection conn = DBConnection.getConnection()){
            String sql = "DELETE from car where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }
}
