package com.carsales.dao;

import com.carsales.model.Car;
import java.util.List;

public interface CarDAO {

    void addCar(Car car);

    Car getCarById(int id);

    List<Car> getAllCars();

    boolean deleteCar(int id);
}
