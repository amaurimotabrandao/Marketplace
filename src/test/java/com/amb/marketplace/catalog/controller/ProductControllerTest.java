package com.amb.marketplace.catalog.controller;

import com.amb.marketplace.base.ResourceNotFoundException;
import com.amb.marketplace.catalog.dto.response.ProductResponse;
import com.amb.marketplace.catalog.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.hamcrest.Matchers.endsWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    private static final String BASE_URL = "/v1/product";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProductService service;

    // ---------- auxiliares ----------

    private Map<String, Object> validRequest() {
        Map<String, Object> map = new HashMap<>();
        map.put("nome", "Camiseta");
        map.put("descricao", "Produto fabricado nacionalmente");
        map.put("preco", new BigDecimal("130.23"));
        map.put("quantidadeEstoque", 50);
        map.put("sku", "CAM-POLO-AZ-M");
        return map;
    }

    private ProductResponse response(UUID id) {
        ProductResponse response = new ProductResponse();
        response.setId(id);
        response.setNome("Camiseta");
        response.setPreco(new BigDecimal("130.23"));
        return response;
    }

    private String json(Object body) {
        return objectMapper.writeValueAsString(body);
    }

    // ---------- POST ----------

    @Test
    void save_deveRetornar201ComLocation() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.save(any())).thenReturn(response(id));

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(validRequest())))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", endsWith(BASE_URL + "/" + id)))
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nome").value("Camiseta"));
    }

    @Test
    void save_comNomeVazio_deveRetornar400SemChamarService() throws Exception {
        Map<String, Object> invalid = validRequest();
        invalid.put("nome", "");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(invalid)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    // ---------- GET por ID ----------

    @Test
    void getId_existente_deveRetornar200() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.getId(id)).thenReturn(response(id));

        mockMvc.perform(get(BASE_URL + "/{uuid}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nome").value("Camiseta"));
    }

    @Test
    void getId_inexistente_deveRetornar404() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.getId(id)).thenReturn(null);

        mockMvc.perform(get(BASE_URL + "/{uuid}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void getId_comUuidInvalido_deveRetornar400() throws Exception {
        mockMvc.perform(get(BASE_URL + "/{uuid}", "abc"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    // ---------- GET todos (paginado) ----------

    @Test
    void getAll_comResultados_deveRetornar200() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.getAll(0, 10, "nome", "ASC", false))
                .thenReturn(new PageImpl<>(List.of(response(id))));

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(id.toString()))
                .andExpect(jsonPath("$.content[0].nome").value("Camiseta"));
    }

    @Test
    void getAll_semResultados_deveRetornar404() throws Exception {
        when(service.getAll(0, 10, "nome", "ASC", false))
                .thenReturn(new PageImpl<>(List.of()));

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAll_comParametros_devePassarValoresAoService() throws Exception {
        when(service.getAll(2, 5, "preco", "DESC", false))
                .thenReturn(new PageImpl<>(List.of(response(UUID.randomUUID()))));

        mockMvc.perform(get(BASE_URL)
                        .param("page", "2")
                        .param("size", "5")
                        .param("orderBy", "preco")
                        .param("direction", "DESC"))
                .andExpect(status().isOk());

        verify(service).getAll(2, 5, "preco", "DESC", false);
    }

    // ---------- PUT ----------

    @Test
    void update_valido_deveRetornar200() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.update(eq(id), any())).thenReturn(response(id));

        mockMvc.perform(put(BASE_URL + "/{uuid}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(validRequest())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void update_semNome_deveRetornar400SemChamarService() throws Exception {
        Map<String, Object> invalid = validRequest();
        invalid.remove("nome");

        mockMvc.perform(put(BASE_URL + "/{uuid}", UUID.randomUUID())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(invalid)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    @Test
    void update_inexistente_deveRetornar404() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.update(eq(id), any()))
                .thenThrow(new ResourceNotFoundException("Produto", id));

        mockMvc.perform(put(BASE_URL + "/{uuid}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(validRequest())))
                .andExpect(status().isNotFound());
    }

    // ---------- PATCH ----------

    @Test
    void patch_apenasUmCampo_deveRetornar200() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.patch(eq(id), any())).thenReturn(response(id));

        mockMvc.perform(patch(BASE_URL + "/{uuid}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(Map.of("preco", new BigDecimal("99.90")))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void patch_comPrecoNegativo_deveRetornar400SemChamarService() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{uuid}", UUID.randomUUID())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(Map.of("preco", new BigDecimal("-1")))))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    @Test
    void patch_inexistente_deveRetornar404() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.patch(eq(id), any()))
                .thenThrow(new ResourceNotFoundException("Produto", id));

        mockMvc.perform(patch(BASE_URL + "/{uuid}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(Map.of("preco", new BigDecimal("99.90")))))
                .andExpect(status().isNotFound());
    }

    // ---------- DELETE ----------

    @Test
    void delete_existente_deveRetornar204() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(service).delete(id);

        mockMvc.perform(delete(BASE_URL + "/{uuid}", id))
                .andExpect(status().isNoContent());

        verify(service).delete(id);
    }

    @Test
    void delete_inexistente_deveRetornar404() throws Exception {
        UUID id = UUID.randomUUID();
        doThrow(new ResourceNotFoundException("Produto", id)).when(service).delete(id);

        mockMvc.perform(delete(BASE_URL + "/{uuid}", id))
                .andExpect(status().isNotFound());
    }
}