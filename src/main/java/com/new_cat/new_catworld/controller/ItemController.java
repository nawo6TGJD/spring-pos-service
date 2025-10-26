package com.new_cat.new_catworld.controller;

import com.new_cat.new_catworld.dto.paginated.PaginatedResponseItemDTO;
import com.new_cat.new_catworld.dto.request.ItemSaveDto;
import com.new_cat.new_catworld.dto.response.ItemGetResponseDTO;
import com.new_cat.new_catworld.service.ItemService;
import com.new_cat.new_catworld.util.StandardsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/item")
public class ItemController {

    @Autowired
    ItemService itemService;

    @PostMapping(path = "save")
    public ResponseEntity<StandardsResponse> saveItem(@RequestBody ItemSaveDto itemSaveDto) {
        String message = itemService.saveItem(itemSaveDto);

        return new ResponseEntity<StandardsResponse>(new StandardsResponse(201, "Succes", message), HttpStatus.CREATED);
    }

    @GetMapping(path = "/get-by-name",
            params = "name"
    )
    public List<ItemGetResponseDTO> itemGetResponseDTOS(String name) {
        List<ItemGetResponseDTO> itemGetResponseDTOS = itemService.getItemByNameAndStatus(name);

        return itemGetResponseDTOS;
    }

    @GetMapping(path = "/get-by-name-by-mapstruckt",
            params = "name"
    )
    public List<ItemGetResponseDTO> getItemByNameAndStatusBymapstruckt(String name) {
        List<ItemGetResponseDTO> itemGetResponseDTOS = itemService.getItemByNameAndStatusBymapstruckt(name);

        return itemGetResponseDTOS;
    }

    @GetMapping(path = "/get-all-itmes-by-status",
    params={"activeStatus","page","size"})

    public ResponseEntity<StandardsResponse> getAllItmesByStatus(boolean activeStatus,int page, int size ) {
        PaginatedResponseItemDTO paginatedResponseItemDTO = itemService.getAllItmesByStatus(activeStatus,page,size);

        return new ResponseEntity<StandardsResponse>(
                new StandardsResponse(201, "hi", paginatedResponseItemDTO),
                HttpStatus.OK
        );

    }


}
