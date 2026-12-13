package com.amb.marketplace.catalog.service;

import com.amb.marketplace.base.BaseService;
import com.amb.marketplace.base.ResourceNotFoundException;
import com.amb.marketplace.catalog.domain.ProductDomain;
import com.amb.marketplace.catalog.dto.request.ProductResquest;
import com.amb.marketplace.catalog.dto.response.ProductResponse;
import com.amb.marketplace.catalog.entity.ProductEntity;
import com.amb.marketplace.catalog.repository.ProductRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService extends BaseService {

    private final ProductRespository respository;
    private final ProductDomain domain;

    public ProductResponse save(ProductResquest request) {

        ProductEntity save = respository.save(request.toEntity());
        save.toDTO(ProductResponse.class);
        return save.toDTO(ProductResponse.class);
    }

    public ProductResponse getId(UUID uuid) {
        ProductEntity entity = respository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));
        return entity.toDTO(ProductResponse.class);
    }

    public Page<ProductResponse> getAll(Integer page, Integer size, String orderBy, String direction) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.Direction.valueOf(direction), orderBy);
        Page<ProductEntity> productEntityPage = respository.findAll(pageRequest);
        return productEntityPage.map(e -> e.toDTO(ProductResponse.class));
    }

    public ProductResponse update(UUID uuid, ProductResquest productResquest) {
        ProductEntity entity = respository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));

        entity.updateFrom(productResquest);

        return respository.save(entity).toDTO(ProductResponse.class);
    }

    public void delete(UUID uuid) {
        ProductEntity entity = respository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));
            respository.delete(entity);
    }

    public ProductResponse patch(UUID uuid, ProductResquest productResquest) {

        ProductEntity entity = respository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));

        entity.patchFrom(productResquest);

        return respository.save(entity).toDTO(ProductResponse.class);
    }
}
