package com.new_cat.new_catworld.dto.request;

import com.new_cat.new_catworld.entity.Item;
import com.new_cat.new_catworld.entity.Orders;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderDetailsSaveDTO {

    private String itemName;
    private int amount;
    private int qty;
    private int item;
    private int orders;

}
