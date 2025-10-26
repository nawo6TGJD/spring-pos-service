package com.new_cat.new_catworld.dto.request;


import com.new_cat.new_catworld.entity.enums.MeasuringUnitType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemSaveDto {


    private String itemName;
    @Enumerated(EnumType.STRING)
    private MeasuringUnitType measuringUnitType;
    private int balance_qty;
    private int suplierPrice;
    private int sellingPrise;

}
