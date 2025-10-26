package com.new_cat.new_catworld.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.Set;

@Entity
public class Customer {

    @Id
    @Column(name = "Customer_id")
    private int CustomerId;

    @Column(name = "Customer_name")
    private String CustomerName;

    @Column(name = "Customer_age")
    private int CustomerAge;

    @Column(name = "Customer_city")
    private String CustomerCity;

    @Column(name = "Customer_number")
    private int CustomerNumber;

    @OneToMany(mappedBy="customer")
    private Set<Orders> order;

    public Customer() {
    }

    public Customer(int customerId, String customerName, int customerAge, String customerCity, int customerNumber) {
        CustomerId = customerId;
        CustomerName = customerName;
        CustomerAge = customerAge;
        CustomerCity = customerCity;
        CustomerNumber = customerNumber;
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
        return "Customer{" +
                "CustomerId=" + CustomerId +
                ", CustomerName='" + CustomerName + '\'' +
                ", CustomerAge=" + CustomerAge +
                ", CustomerCity='" + CustomerCity + '\'' +
                ", CustomerNumber=" + CustomerNumber +
                '}';
    }
}
