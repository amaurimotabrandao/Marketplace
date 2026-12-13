package com.amb.marketplace.catalog.dto.request;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.base.ValidationGroups.Create;
import com.amb.marketplace.base.ValidationGroups.Patch;
import com.amb.marketplace.base.ValidationGroups.Update;
import com.amb.marketplace.catalog.entity.ProductEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class ProductResquest extends BaseDto<ProductEntity> {

    @Schema(description = "Nome do produto", example = "Camiseta")
    @NotEmpty(groups = {Create.class, Update.class})
    @Size(max = 150, groups = {Create.class, Update.class})
    private String nome;

    @Schema(description = "Descrição do produto", example = "Produto fabricado nacionalmente pela marca IT")
    @NotEmpty(groups = {Create.class, Update.class})
    @Size(max = 1000, groups = {Create.class, Update.class})
    private String descricao;

    @Schema(description = "Preço do produto", example = "130.23", type = "number")
    @NotNull(groups = {Create.class, Update.class})
    @Positive(groups = {Create.class, Update.class, Patch.class})
    private BigDecimal preco;

    @Schema(description = "Quantidade estoque", example = "50", type = "number")
    @NotNull(groups = {Create.class, Update.class})
    @Min(value = 0, groups = {Create.class, Update.class, Patch.class})
    private Integer quantidadeEstoque;

    @Schema(description = "Código único do produto no catálogo do negócio", example = "CAM-POLO-AZ-M")
    @NotEmpty(groups = {Create.class, Update.class})
    private String sku;

    @Schema(description = "Indica se o produto está ativo(True) ou inativo(False)", example = "true")
    private Boolean ativo = Boolean.TRUE;
}
