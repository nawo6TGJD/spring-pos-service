package com.new_cat.new_catworld.service;

import com.new_cat.new_catworld.dto.CustomerDTO;
import com.new_cat.new_catworld.dto.request.CustomerUpdateDTO;
import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;

import java.util.List;

public interface CustomerService {
    public String saveCustomer(CustomerDTO customerDTO);

    String updateCustomer(CustomerUpdateDTO customerUpdateDTO);

    CustomerDTO getCustomerById(int customerid);

    List<CustomerDTO> getAllCustomers();

    String deleteCustomer(int id);


}
