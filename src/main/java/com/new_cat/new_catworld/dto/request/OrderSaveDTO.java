package com.new_cat.new_catworld.dto.request;

import com.new_cat.new_catworld.entity.Customer;
import com.new_cat.new_catworld.entity.OrderDetail;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderSaveDTO {



    private int customer;
    private Date date;
    private List<OrderDetailsSaveDTO> orderDetailsSaveDTOS;
}
