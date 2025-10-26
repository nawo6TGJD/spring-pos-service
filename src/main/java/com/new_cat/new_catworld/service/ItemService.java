package com.new_cat.new_catworld.service;

import com.new_cat.new_catworld.dto.paginated.PaginatedResponseItemDTO;
import com.new_cat.new_catworld.dto.request.ItemSaveDto;
import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ItemService {
    String saveItem(ItemSaveDto itemSaveDto);



    List<ItemGetResponseDTO> getItemByNameAndStatus(String name);

    List<ItemGetResponseDTO> getItemByNameAndStatusBymapstruckt(String name);

    PaginatedResponseItemDTO getAllItmesByStatus(boolean activeStatus, int page, int size);
}
