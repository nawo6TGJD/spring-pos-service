package com.new_cat.new_catworld.controller;
import com.new_cat.new_catworld.dto.request.OrderSaveDTO;
import com.new_cat.new_catworld.util.StandardsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("api/v1/orders")
public class OrderController {

@PostMapping("SaveOrder")
    public ResponseEntity<StandardsResponse> ordersave (@RequestBody OrderSaveDTO orderSaveDTO){
        System.out.println(orderSaveDTO);

        return new ResponseEntity<StandardsResponse>(new StandardsResponse(201, "Succes", 2), HttpStatus.CREATED);

    }

}
