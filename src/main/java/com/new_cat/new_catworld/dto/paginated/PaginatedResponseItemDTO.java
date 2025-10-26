package com.new_cat.new_catworld.dto.paginated;

import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;

import java.util.List;

public class PaginatedResponseItemDTO {
    List<ItemGetResponseDTO> list;
    private long dataCount;
}
