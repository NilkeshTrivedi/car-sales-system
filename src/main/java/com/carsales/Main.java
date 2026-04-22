package com.carsales;

import com.carsales.dao.CarDAO;
import com.carsales.dao.CarDAOImpl;
import com.carsales.model.Car;

public class Main {

    public static void main(String[] args){
        CarDAO dao = new CarDAOImpl();

        Car car = new Car();

        car.setBrand("Honda");
        car.setModel("City");
        car.setPrice(1200000);
        car.setFuelType("Petrol/Diesel");
        car.setStatus("AVAILABLE");

        dao.addCar(car);
        System.out.println("Car Added Successfully");

        Car fetched = dao.getCarById(8);
        System.out.println("Fetched Car : " + fetched.getBrand() + " " + fetched.getModel());
    }
}
