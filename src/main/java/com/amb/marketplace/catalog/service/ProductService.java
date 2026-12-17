package com.amb.marketplace.catalog.service;

import com.amb.marketplace.base.BaseService;
import com.amb.marketplace.base.ResourceNotFoundException;
import com.amb.marketplace.catalog.domain.ProductDomain;
import com.amb.marketplace.catalog.dto.request.ProductRequest;
import com.amb.marketplace.catalog.dto.request.ProductStatusRequest;
import com.amb.marketplace.catalog.dto.response.ProductResponse;
import com.amb.marketplace.catalog.entity.ProductEntity;
import com.amb.marketplace.catalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService extends BaseService {

    private final ProductRepository repository;
    private final ProductDomain domain;

    public ProductResponse save(ProductRequest request) {
        ProductEntity save = repository.save(request.toEntity());
        return save.toDTO(ProductResponse.class);
    }

    public ProductResponse getId(UUID uuid) {
        ProductEntity entity = repository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));
        return entity.toDTO(ProductResponse.class);
    }

    public Page<ProductResponse> getAll(Integer page, Integer size, String orderBy, String direction, Boolean itensDeletados) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.Direction.valueOf(direction), orderBy);
        Page<ProductEntity> productEntityPage = repository.findByAtivo(pageRequest, !itensDeletados);
        return productEntityPage.map(e -> e.toDTO(ProductResponse.class));
    }

    public ProductResponse update(UUID uuid, ProductRequest productRequest) {
        ProductEntity entity = repository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));

        domain.validUpdate(entity);
        entity.updateFrom(productRequest);

        return repository.save(entity).toDTO(ProductResponse.class);
    }

    public void delete(UUID uuid) {
        ProductEntity entity = repository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));
        entity.setAtivo(Boolean.FALSE);
        repository.save(entity);
    }

    public ProductResponse patch(UUID uuid, ProductStatusRequest productStatusRequest) {

        ProductEntity entity = repository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", uuid));

        domain.validStatusUpdate(entity, productStatusRequest.getAtivo());
        entity.patchFrom(productStatusRequest);

        return repository.save(entity).toDTO(ProductResponse.class);
    }
}
