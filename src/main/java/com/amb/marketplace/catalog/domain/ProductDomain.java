package com.amb.marketplace.catalog.domain;

import com.amb.marketplace.base.exception.BadRequestException;
import com.amb.marketplace.base.BaseDomain;
import com.amb.marketplace.base.exception.ConflictException;
import com.amb.marketplace.catalog.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductDomain extends BaseDomain {
    public void validUpdate(ProductEntity entity) {
        if (!entity.getAtivo()) {
            throw new BadRequestException("produto inativo não pode ser alterado");
        }
    }

    public void validStatusUpdate(ProductEntity entity, Boolean newStatus) {
        if (entity.getAtivo().equals(newStatus)) {
            throw new ConflictException("produto já está com o status ",  newStatus);
        }
    }
}
