package com.new_cat.new_catworld.util.mappers;


import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;
import com.new_cat.new_catworld.entity.Item;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {
    List<ItemGetResponseDTO> entityListToDtoList(List<Item> itemList);
}
