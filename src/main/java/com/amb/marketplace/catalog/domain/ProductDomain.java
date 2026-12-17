package com.amb.marketplace.catalog.domain;

import com.amb.marketplace.base.BadRequestException;
import com.amb.marketplace.base.BaseDomain;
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
            throw new BadRequestException("produto já está com o status ",  newStatus);
        }
    }
}
