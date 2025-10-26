package com.new_cat.new_catworld.controller;

import com.new_cat.new_catworld.dto.CustomerDTO;
import com.new_cat.new_catworld.dto.request.CustomerUpdateDTO;
import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;
import com.new_cat.new_catworld.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customer")
@CrossOrigin
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @PostMapping("save")
    public String saveCustomer(@RequestBody CustomerDTO customerDTO) {
        customerService.saveCustomer(customerDTO);

        return "saved";
    }

    @PutMapping("update")
    public String updateCustomer(@RequestBody CustomerUpdateDTO customerUpdateDTO) {
        customerService.updateCustomer(customerUpdateDTO);
        return "updated";
    }

    @GetMapping(path = "get-by-id",
            params = "customerid"
    )
    public CustomerDTO getCustomerById(int customerid) {
        CustomerDTO customerDTO = customerService.getCustomerById(customerid);
        return customerDTO;
    }
   @GetMapping(path = "get-all-customers")
    public List<CustomerDTO> getAllCustomers(){
        List<CustomerDTO> allCustomers =customerService.getAllCustomers();
        return allCustomers;
   }

   @DeleteMapping(path = "delete customer/{id}")
   public String deleteCustomer (int id){

        String delemasg=customerService.deleteCustomer(id);

        return delemasg;
   }


}

