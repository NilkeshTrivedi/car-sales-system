package com.carsales;

import com.carsales.dao.CarDAO;
import com.carsales.dao.CarDAOImpl;
import com.carsales.dao.CustomerDAO;
import com.carsales.dao.CustomerDAOImpl;
import com.carsales.model.Car;
import com.carsales.model.Customer;

public class Main {

    public static void main(String[] args){
        CarDAO dao = new CarDAOImpl();

        Car car = new Car();

        Customer cust = new Customer();

        CustomerDAO cdao = new CustomerDAOImpl();


//        dao.addCar(car);
//        System.out.println("Car Added Successfully");


        cdao.addCustomer(cust);
        System.out.println("Customer added successfully");

        for(Car obj : dao.getAllCars()) {
            System.out.println(obj);
        }
    }
}
