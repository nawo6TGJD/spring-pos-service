package com.new_cat.new_catworld.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class OrderDetail {
    @Id
    @Column(name = "OrderDetail_Id")
    private int OrderDetailId;

    @Column(name = "Item_name")
    private String itemName;

    @Column(name = "Amount")
    private int amount;

    @Column(name = "Quty")
    private int qty;

    @ManyToOne
    @JoinColumn(name="item_Id", nullable=false)
    private Item item;

    @ManyToOne
    @JoinColumn(name="Order_Id", nullable=false)
    private Orders orders;

}
