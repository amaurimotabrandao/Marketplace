package com.amb.marketplace.catalog.domain;

import com.amb.marketplace.base.exception.ConflictException;
import com.amb.marketplace.catalog.entity.ProductEntity;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductDomainTest {

    private final ProductDomain domain = new ProductDomain();

    private ProductEntity produto(boolean ativo) {
        ProductEntity entity = new ProductEntity();
        entity.setAtivo(ativo);
        return entity;
    }

    // ---------- validUpdate ----------

    @Test
    void validUpdate_produtoAtivo_naoDeveLancarExcecao() {
        assertThatCode(() -> domain.validUpdate(produto(true)))
                .doesNotThrowAnyException();
    }

    @Test
    void validUpdate_produtoInativo_deveLancarConflictException() {
        assertThatThrownBy(() -> domain.validUpdate(produto(false)))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("produto inativo não pode ser alterado");
    }

    // ---------- validStatusUpdate ----------

    @Test
    void validStatusUpdate_ativoParaInativo_naoDeveLancarExcecao() {
        assertThatCode(() -> domain.validStatusUpdate(produto(true), false))
                .doesNotThrowAnyException();
    }

    @Test
    void validStatusUpdate_inativoParaAtivo_naoDeveLancarExcecao() {
        assertThatCode(() -> domain.validStatusUpdate(produto(false), true))
                .doesNotThrowAnyException();
    }

    @Test
    void validStatusUpdate_mesmoStatusAtivo_deveLancarConflictException() {
        assertThatThrownBy(() -> domain.validStatusUpdate(produto(true), true))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("produto já está com o status");
    }

    @Test
    void validStatusUpdate_mesmoStatusInativo_deveLancarConflictException() {
        assertThatThrownBy(() -> domain.validStatusUpdate(produto(false), false))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("produto já está com o status");;
    }
}