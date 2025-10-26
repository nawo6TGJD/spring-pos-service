package com.new_cat.new_catworld.service.IMPL;

import com.new_cat.new_catworld.dto.paginated.PaginatedResponseItemDTO;
import com.new_cat.new_catworld.dto.request.ItemSaveDto;
import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;
import com.new_cat.new_catworld.entity.Item;
import com.new_cat.new_catworld.repo.ItemRepo;
import com.new_cat.new_catworld.service.ItemService;
import com.new_cat.new_catworld.util.mappers.ItemMapper;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceIMPL implements ItemService {

    @Autowired
    private ItemRepo itemRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Override
    public String saveItem(ItemSaveDto itemSaveDto) {
        Item item = modelMapper.map(itemSaveDto, Item.class);

        // Use getId() if your entity field is "id"
        if (!itemRepo.existsById(item.getItemId())) {
            itemRepo.save(item);
            return "Item saved successfully";
        } else {
            return "Item already exists";
        }
    }

    @Override
    public List<ItemGetResponseDTO> getItemByNameAndStatus(String name) {
        boolean active = true;
        List<Item> items = itemRepo.findAllByItemNameAndActiveState(name, active);

        List<ItemGetResponseDTO> itemGetResponseDTOS=modelMapper.map(items, new TypeToken<List<ItemGetResponseDTO>>(){}.getType());

        return itemGetResponseDTOS;
    }

    @Override
    public List<ItemGetResponseDTO> getItemByNameAndStatusBymapstruckt(String name) {
        boolean active = true;
        List<Item> items = itemRepo.findAllByItemNameAndActiveState(name, active);

        List<ItemGetResponseDTO> itemGetResponseDTOS=itemMapper.entityListToDtoList(items);

        return itemGetResponseDTOS;


    }

    @Override
    public PaginatedResponseItemDTO getAllItmesByStatus(boolean activeStatus, int page, int size) {


        return null;
    }


}
