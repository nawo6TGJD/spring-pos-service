package com.new_cat.new_catworld.dto.response;

import com.new_cat.new_catworld.entity.enums.MeasuringUnitType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemGetResponseDTO {

    private int itemId;
    private String itemName;
    private int balance_qty;
    private int suplierPrice;
    private int sellingPrise;
    private boolean activeState;

}
