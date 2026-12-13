package com.amb.marketplace.catalog.repository;

import com.amb.marketplace.catalog.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductRespository extends JpaRepository<ProductEntity, UUID> {

}
