package com.new_cat.new_catworld.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Orders {

    @Id
    @Column(name = "Order_Id")
    private int OrderId;

    @ManyToOne
    @JoinColumn(name="Customer_Id", nullable=false)
    private Customer customer;
    //customer - order -----> many to one

    @Column(name = "order_date", columnDefinition = "DATETIME")
    private Date date;


    @OneToMany(mappedBy="orders")
    private Set<OrderDetail> orderDetails;

}
