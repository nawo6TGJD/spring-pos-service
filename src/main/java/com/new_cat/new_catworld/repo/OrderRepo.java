package com.new_cat.new_catworld.repo;

import com.new_cat.new_catworld.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface OrderRepo  extends JpaRepository<Orders,Integer> {
}
