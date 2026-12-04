package com.miguel.crud.produtos.infrastructure.repository;

import com.miguel.crud.produtos.infrastructure.entitys.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
