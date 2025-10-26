package com.new_cat.new_catworld.controller;
import com.new_cat.new_catworld.dto.request.OrderSaveDTO;
import com.new_cat.new_catworld.service.OrderService;
import com.new_cat.new_catworld.util.StandardsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("api/v1/orders")
public class OrderController {


    @Autowired
    OrderService orderService;

@PostMapping("SaveOrder")
    public ResponseEntity<StandardsResponse> ordersave (@RequestBody OrderSaveDTO orderSaveDTO){
        String id = orderService.saveOrder(orderSaveDTO);

        return new ResponseEntity<StandardsResponse>(new StandardsResponse(201, "Succes", 2), HttpStatus.CREATED);

    }

}
