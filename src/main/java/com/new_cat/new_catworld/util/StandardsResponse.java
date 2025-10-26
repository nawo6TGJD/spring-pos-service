package com.new_cat.new_catworld.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StandardsResponse {

    private int code;
    private String massage;
    private Object data;


}
