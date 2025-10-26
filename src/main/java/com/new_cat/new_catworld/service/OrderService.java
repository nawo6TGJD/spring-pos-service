package com.new_cat.new_catworld.service;

import com.new_cat.new_catworld.dto.request.OrderSaveDTO;

public interface OrderService {
    String saveOrder(OrderSaveDTO orderSaveDTO);
}
