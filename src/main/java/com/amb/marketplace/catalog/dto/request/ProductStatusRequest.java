package com.amb.marketplace.catalog.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductStatusRequest {

    @NotNull
    @Schema(description = "Indica se o produto está ativo (true) ou inativo (false)", example = "true")
    private Boolean ativo;
}
