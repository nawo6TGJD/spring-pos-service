package com.new_cat.new_catworld.entity;

import com.new_cat.new_catworld.entity.enums.MeasuringUnitType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "Items")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Item {

    @Id
    @Column(name = "Item_Id")
    @GeneratedValue(strategy = GenerationType.AUTO )
    private int itemId;

    @Column(name = "Item_Name", length = 100, nullable = false)
    private String itemName;

    @Enumerated(EnumType.STRING)
    @Column(name = "Mesure_Type", length = 100, nullable = false)
    private MeasuringUnitType measuringUnitType;

    @Column(name = "Balance_Qty", length = 100, nullable = false)
    private int balance_qty;

    @Column(name = "Suplier_Price", length = 100, nullable = false)
    private int suplierPrice;

    @Column(name = "Selling_Price", length = 100, nullable = false)
    private int sellingPrise;

    @Column(name = "Active_status", columnDefinition = "TINYINT default 0")
    private boolean activeState;
    @OneToMany(mappedBy="item")
    private Set<OrderDetail> orderDetails;
}
