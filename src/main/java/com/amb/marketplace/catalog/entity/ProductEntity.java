package com.amb.marketplace.catalog.entity;

import com.amb.marketplace.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Getter
@Setter
@Table(schema = "marketplace", name = "product")
public class ProductEntity extends BaseEntity {
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer quantidadeEstoque;
    private String sku;
    private boolean ativo;
}
