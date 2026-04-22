package com.carsales.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Sale {

    private int id;
    private int carId;
    private int customerId;
    private LocalDate saleDate;
    private double finalPrice;

    public Sale(){

    }

    public Sale(int id, int carId, int customerId, LocalDate saleDate, double finalPrice){
        this.id = id;
        this.carId = carId;
        this.customerId = customerId;
        this.saleDate = saleDate;
        this.finalPrice = finalPrice;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public int getCarId(){
        return carId;
    }
    public void setCarId(int carId){
        this.carId = carId;
    }

    public int getCustomerId(){
        return customerId;
    }
    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }

    public LocalDate getSaleDate(){
        return saleDate;
    }
    public void setSaleDate(LocalDate saleDate){
        this.saleDate = saleDate;
    }

    public double getfinalPrice(){
        return finalPrice;
    }
    public void setFinalPrice(double finalPrice){
        this.finalPrice = finalPrice;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", carId='" + carId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", saleDate=" + saleDate +
                ", finalPrice='" + finalPrice + '\'' +
                '}';
    }
}