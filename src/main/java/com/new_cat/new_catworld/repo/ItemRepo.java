package com.new_cat.new_catworld.repo;

import com.new_cat.new_catworld.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepo extends JpaRepository<Item,Integer> {
    boolean existsByItemName(String itemName);


    List<Item> findAllByItemNameAndActiveState(String name, boolean b);



}
