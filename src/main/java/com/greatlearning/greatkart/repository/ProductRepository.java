package com.greatlearning.greatkart.repository;

import com.greatlearning.greatkart.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Query methods
    Optional<Product> findByName(String name);

    //@Query("Select * from Product where name =name")
    //Product someCustomQuery(@Param("name") String name, String price);
    @Query("SELECT p FROM Product p WHERE p.name = :name AND p.price = :price")
    Product someCustomQuery(@Param("name") String name, @Param("price") String price);
}



