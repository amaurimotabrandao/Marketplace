package com.amb.marketplace.catalog.controller;

import com.amb.marketplace.base.BaseController;
import com.amb.marketplace.base.MarcketplaceError;
import com.amb.marketplace.base.ValidationGroups.Create;
import com.amb.marketplace.base.ValidationGroups.Patch;
import com.amb.marketplace.base.ValidationGroups.Update;
import com.amb.marketplace.catalog.dto.request.ProductResquest;
import com.amb.marketplace.catalog.dto.response.ProductResponse;
import com.amb.marketplace.catalog.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Tag(name = "Produtos", description = "Operações de cadastro, consulta, atualização e remoção de produtos")
@RequiredArgsConstructor
@RequestMapping(value = "/v1/product")
@RestController
public class ProductController extends BaseController {

    private final ProductService service;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "save",
            summary = "Salva um produto",
            description = "Grava todos os dados do produto",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Produto salvo com sucesso",
                            content = @Content(
                                    schema = @Schema(implementation = ProductResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    )
            }
    )
    public ResponseEntity<?> save(@RequestBody  @Validated(Create.class) ProductResquest request) {
        ProductResponse saved = service.save(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{uuid}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping(value = "/{uuid}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "getId",
            summary = "Busca um produto",
            description = "Busca um produto por UUID especifico",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Produto encontrado com sucesso",
                            content = @Content(
                                    schema = @Schema(implementation = ProductResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    )
            }
    )
    public ResponseEntity<?>getId(@PathVariable UUID uuid) {
        ProductResponse productResponse = service.getId(uuid);
        if (productResponse != null) {
            return ResponseEntity.ok(productResponse);
        }
        return ResponseEntity.notFound().build();
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "getAll",
            summary = "Busca todos os produto",
            description = "Busca todos os produtos páginado",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Produtos encontrados com sucesso",
                            content = @Content(
                                    schema = @Schema(implementation = ProductResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    )
            }
    )
    public ResponseEntity<?>getAll(@RequestParam(value = "page", defaultValue = "0") Integer page,
                                   @RequestParam(value = "size", defaultValue = "10") Integer size,
                                   @RequestParam(value = "orderBy", defaultValue = "nome") String orderBy,
                                   @RequestParam(value = "direction", defaultValue = "ASC") String direction) {
        Page<ProductResponse> productResponsePage = service.getAll(page, size, orderBy, direction);
        return productResponsePage.hasContent() ?
                ResponseEntity.ok(productResponsePage) :
                ResponseEntity.notFound().build();
    }


    @PutMapping(value = "/{uuid}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "update",
            summary = "Atualiza um produto",
            description = "Atualiza um produto pelo uuid",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Produto atualizado com sucesso",
                            content = @Content(
                                    schema = @Schema(implementation = ProductResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    )
            }
    )
    public ResponseEntity<?>update(@PathVariable UUID uuid, @RequestBody @Validated(Update.class) ProductResquest productResquest) {
        ProductResponse update = service.update(uuid, productResquest);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping(value = "/{uuid}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "delete",
            summary = "Deleta um produto",
            description = "Deleta um produto pelo uuid",
            responses = {
                    @ApiResponse(
                            responseCode = "204",
                            description = "Produto deletado com sucesso",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    )
            }
    )
    public ResponseEntity<?>delete(@PathVariable UUID uuid) {
        service.delete(uuid);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping(value = "/{uuid}", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "patch",
            summary = "Atualiza propriedade de um produto",
            description = "Atualiza a propriedade passada de um produto pelo uuid",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Produto atualizado com sucesso",
                            content = @Content(
                                    schema = @Schema(implementation = ProductResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(
                                    schema = @Schema(implementation = MarcketplaceError.class)
                            )
                    )
            }
    )
    public ResponseEntity<?>patch(@PathVariable UUID uuid, @RequestBody @Validated(Patch.class) ProductResquest productResquest) {
        ProductResponse update = service.patch(uuid, productResquest);
        return ResponseEntity.ok(update);
    }


}
