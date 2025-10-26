package com.new_cat.new_catworld.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

public class CustomerDTO {
    private int CustomerId;
    private String CustomerName;
    private int CustomerAge;
    private String CustomerCity;
    private int CustomerNumber;

    public CustomerDTO(int customerId, String customerName, int customerAge, String customerCity, int customerNumber) {
        CustomerId = customerId;
        CustomerName = customerName;
        CustomerAge = customerAge;
        CustomerCity = customerCity;
        CustomerNumber = customerNumber;
    }

    public CustomerDTO() {
    }

    public int getCustomerId() {
        return CustomerId;
    }

    public void setCustomerId(int customerId) {
        CustomerId = customerId;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public int getCustomerAge() {
        return CustomerAge;
    }

    public void setCustomerAge(int customerAge) {
        CustomerAge = customerAge;
    }

    public String getCustomerCity() {
        return CustomerCity;
    }

    public void setCustomerCity(String customerCity) {
        CustomerCity = customerCity;
    }

    public int getCustomerNumber() {
        return CustomerNumber;
    }

    public void setCustomerNumber(int customerNumber) {
        CustomerNumber = customerNumber;
    }

    @Override
    public String toString() {
        return "CustomerDTO{" +
                "CustomerId=" + CustomerId +
                ", CustomerName='" + CustomerName + '\'' +
                ", CustomerAge=" + CustomerAge +
                ", CustomerCity='" + CustomerCity + '\'' +
                ", CustomerNumber=" + CustomerNumber +
                '}';
    }
}
