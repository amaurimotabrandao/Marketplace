package com.amb.marketplace.catalog.repository;

import com.amb.marketplace.catalog.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {

    Page<ProductEntity> findByAtivo(PageRequest pageRequest, Boolean itensDeletados);
}
