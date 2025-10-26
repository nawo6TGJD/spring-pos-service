package com.new_cat.new_catworld.service.IMPL;

import com.new_cat.new_catworld.dto.CustomerDTO;
import com.new_cat.new_catworld.dto.request.CustomerUpdateDTO;
import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;
import com.new_cat.new_catworld.entity.Customer;
import com.new_cat.new_catworld.repo.CustomerRepo;
import com.new_cat.new_catworld.repo.ItemRepo;
import com.new_cat.new_catworld.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceIMPL implements CustomerService {

    @Autowired
    CustomerRepo customerRepo;
    @Autowired
    ItemRepo itemRepo;

    @Override
    public String saveCustomer(CustomerDTO customerDTO) {

        Customer customer = new Customer(
                customerDTO.getCustomerId(),
                customerDTO.getCustomerName(),
                customerDTO.getCustomerAge(),
                customerDTO.getCustomerCity(),
                customerDTO.getCustomerNumber()
        );
        customerRepo.save(customer);

        return customerDTO.getCustomerCity();
    }

    @Override
    public String updateCustomer(CustomerUpdateDTO customerUpdateDTO) {
        if (customerRepo.existsById(customerUpdateDTO.getCustomerId())) {
            Customer customer = customerRepo.getReferenceById(customerUpdateDTO.getCustomerId());
            customer.setCustomerName(customerUpdateDTO.getCustomerName());
            customer.setCustomerCity(customerUpdateDTO.getCustomerCity());
            customer.setCustomerNumber(customerUpdateDTO.getCustomerNumber());

            customerRepo.save(customer);

        } else {
            throw new RuntimeException("id is not exist");
        }
        return "update";
    }

    @Override
    public CustomerDTO getCustomerById(int customerid) {
        if (customerRepo.existsById(customerid)) {
            Customer customer = customerRepo.getReferenceById(customerid);
            CustomerDTO customerDTO = new CustomerDTO(
                    customer.getCustomerId(),
                    customer.getCustomerName(),
                    customer.getCustomerAge(),
                    customer.getCustomerCity(),
                    customer.getCustomerNumber()
            );
            return customerDTO;

        } else {
            throw new RuntimeException("there is no id ");
        }
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        List<Customer> getAllCustomers = customerRepo.findAll();
        List<CustomerDTO> customerDTOList = new ArrayList<>();
        for (Customer customer : getAllCustomers) {
            CustomerDTO customerDTO = new CustomerDTO(
                    customer.getCustomerId(),
                    customer.getCustomerName(),
                    customer.getCustomerAge(),
                    customer.getCustomerCity(),
                    customer.getCustomerNumber()
            );
            customerDTOList.add(customerDTO);
        }


        return customerDTOList;
    }

    @Override
    public String deleteCustomer(int id) {
        if (customerRepo.existsById(id)) {
            customerRepo.deleteById(id);

        } else {
            throw new RuntimeException("Id is not exist");
        }
        return "delete succesfull";


    }


}
