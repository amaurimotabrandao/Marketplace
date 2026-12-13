package com.amb.marketplace.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record MarcketplaceError(

        @Schema(description = "Data que o requet foi realizado", example = "2026-12-13T12:02:23.418149")
        LocalDateTime timestamp,

        @Schema(description = "Status Code da operação", example = "404")
        Integer status,

        @Schema(description = "Erro que aconteceu", example = "Conflito de dados")
        String erro,

        @Schema(description = "Mensagem do erro que ocorreu", example = "Já existe um registro com os mesmos dados únicos (por exemplo, SKU duplicado)")
        String mensagem,

        @Schema(description = "Path do recurso que foi chamado", example = "/api/marketplace/v1/product")
        String path,

        @Schema(description = "Erros de validação por campo (chave: nome do campo, valor: mensagem)",
                example = "{\"name\": \"O nome é obrigatório\", \"price\": \"O preço deve ser maior que zero\"}")
        Map<String, String> campos
)
{ }