package com.amb.marketplace.catalog.entity;

import com.amb.marketplace.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;


@Entity
@Getter
@Setter
@Table(schema = "marketplace", name = "product")
public class ProductEntity extends BaseEntity {
    @NotEmpty
    private String nome;

    @NotEmpty
    private String descricao;

    @PositiveOrZero
    private BigDecimal preco;

    @PositiveOrZero
    private Integer quantidadeEstoque;

    @Length(min = 11, max = 11)
    private String sku;
}
