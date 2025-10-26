package com.new_cat.new_catworld.dto.request;

public class CustomerUpdateDTO {


    private int CustomerId;
    private String CustomerName;
    private String CustomerCity;
    private int CustomerNumber;


    public CustomerUpdateDTO() {

    }

    public CustomerUpdateDTO(int customerId, String customerName, String customerCity, int customerNumber) {
        CustomerId = customerId;
        CustomerName = customerName;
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
        return "CustomerUpdateDTO{" +
                "CustomerId=" + CustomerId +
                ", CustomerName='" + CustomerName + '\'' +
                ", CustomerCity='" + CustomerCity + '\'' +
                ", CustomerNumber=" + CustomerNumber +
                '}';
    }
}
