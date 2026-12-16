package com.amb.marketplace.catalog.dto.request;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.base.ValidationGroups;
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
public class ProductRequest extends BaseDto<ProductEntity> {

    @Schema(description = "Nome do produto", example = "Camiseta")
    @NotBlank(groups = {Create.class, Update.class})
    @Size(max = 150, groups = {Create.class, Update.class, Patch.class})
    private String nome;

    @Schema(description = "Descrição do produto", example = "Produto fabricado nacionalmente pela marca IT")
    @NotBlank(groups = {Create.class, Update.class})
    @Size(max = 1000, groups = {Create.class, Update.class, Patch.class})
    private String descricao;

    @Schema(description = "Preço do produto", example = "130.23", type = "number")
    @NotNull(groups = {Create.class, Update.class})
    @PositiveOrZero(groups = {Create.class, Update.class, Patch.class})
    private BigDecimal preco;

    @Schema(description = "Quantidade estoque", example = "50", type = "number")
    @NotNull(groups = {Create.class, Update.class})
    @PositiveOrZero(groups = {Create.class, Update.class, Patch.class})
    private Integer quantidadeEstoque;

    @Schema(description = "Código único do produto no catálogo do negócio", example = "CAMPOLOAZMR")
    @NotBlank(groups = {Create.class, Update.class})
    @Size(max = 11, min = 11, groups = {Create.class, Update.class, Patch.class})
    private String sku;

    @Schema(description = "Indica se o produto está ativo (true) ou inativo (false)", example = "true")
    @NotNull(groups = {ValidationGroups.Create.class, ValidationGroups.Update.class})
    private Boolean ativo = Boolean.TRUE;

}