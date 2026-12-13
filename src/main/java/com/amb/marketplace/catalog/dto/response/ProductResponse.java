package com.amb.marketplace.catalog.dto.response;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.catalog.entity.ProductEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductResponse extends BaseDto<ProductEntity> {
    @Schema(description = "Nome do produto", example = "Camiseta")
    private String nome;

    @Schema(description = "Descrição do produto", example = "Produto fabricado nacionalmente pela marca IT")
    private String descricao;

    @Schema(description = "Preço do produto", example = "130.23", type = "number")
    private BigDecimal preco;

    @Schema(description = "Quantidade estoque", example = "50", type = "number")
    private Integer quantidadeEstoque;

    @Schema(description = "Código único do produto no catálogo do negócio", example = "CAM-POLO-AZ-M")
    private String sku;

    @Schema(description = "Indica se o produto está ativo(True) ou inativo(False)", example = "true")
    private Boolean ativo = Boolean.TRUE;
 }
