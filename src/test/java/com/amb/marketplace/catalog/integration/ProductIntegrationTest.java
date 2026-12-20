package com.amb.marketplace.catalog.integration;

import com.amb.marketplace.catalog.entity.ProductEntity;
import com.amb.marketplace.catalog.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class ProductIntegrationTest {

    private static final String BASE_URL = "/api/marketplace/v1/product";
    private static final String BUSINESS_ID = "11111111-1111-1111-1111-111111111111";
    private static final String USER_ID = "22222222-2222-2222-2222-222222222222";

    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:17")
                    .withDatabaseName("marketplace_test")
                    .withUsername("test")
                    .withPassword("test");

    @DynamicPropertySource
    static void configureDatabase(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void cleanProducts() {
        productRepository.deleteAllInBatch();
    }

    @Test
    void deveCriarProdutoEConsultarProdutoPersistido() throws Exception {
        String response = createProduct("SKU00000001")
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.ativo").value(true))
                .andReturn().getResponse().getContentAsString();

        String id = objectMapper.readTree(response).get("id").asText();

        mockMvc.perform(withContext(get(BASE_URL + "/{uuid}", id)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.nome").value("Produto de integração"))
                .andExpect(jsonPath("$.sku").value("SKU00000001"))
                .andExpect(jsonPath("$.ativo").value(true));

        assertThat(productRepository.findById(UUID.fromString(id))).isPresent();
    }

    @Test
    void naoDevePermitirSkuDuplicadoNaMesmaEmpresa() throws Exception {
        createProduct("SKU00000002")
                .andExpect(status().isCreated());

        mockMvc.perform(withContext(post(BASE_URL))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(productJson("SKU00000002")))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void devePermitirReutilizarSkuDepoisDeDesativarProduto() throws Exception {
        String response = createProduct("SKU00000003")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String firstId = objectMapper.readTree(response).get("id").asString();

        mockMvc.perform(withContext(patch(BASE_URL + "/{uuid}/status", firstId))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ativo": false}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ativo").value(false));

        createProduct("SKU00000003")
                .andExpect(status().isCreated());

        assertThat(productRepository.count()).isEqualTo(2);
    }

    @Test
    void naoDevePermitirReativarProdutoQuandoSkuJaFoiReutilizado() throws Exception {
        String response = createProduct("SKU00000004")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String firstId = objectMapper.readTree(response).get("id").asString();

        mockMvc.perform(patch(BASE_URL + "/{uuid}/status", firstId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ativo": false}
                                """))
                .andExpect(status().isOk());

        createProduct("SKU00000004")
                .andExpect(status().isCreated());

        mockMvc.perform(patch(BASE_URL + "/{uuid}/status", firstId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ativo": true}
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void naoDeveAtualizarProdutoInativo() throws Exception {
        String response = createProduct("SKU00000005")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String id = objectMapper.readTree(response).get("id").asString();

        mockMvc.perform(withContext(patch(BASE_URL + "/{uuid}/status", id))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ativo": false}
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(withContext(put(BASE_URL + "/{uuid}", id))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(productJson("SKU00000005")))
                .andExpect(status().isConflict());
    }

    @Test
    void deveRetornarConflitoAoSolicitarMesmoStatus() throws Exception {
        String response = createProduct("SKU00000006")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String id = objectMapper.readTree(response).get("id").asString();

        mockMvc.perform(patch(BASE_URL + "/{uuid}/status", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ativo": true}
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void deveListarProdutosAtivosEInativosSeparadamente() throws Exception {
        String response = createProduct("SKU00000007")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String id = objectMapper.readTree(response).get("id").asString();

        mockMvc.perform(patch(BASE_URL + "/{uuid}/status", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"ativo": false}
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(withContext(get(BASE_URL)).param("itensDeletados", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(0));

        mockMvc.perform(withContext(get(BASE_URL)).param("itensDeletados", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].ativo").value(false));
    }

    private MockHttpServletRequestBuilder withContext(MockHttpServletRequestBuilder request) {
        return request.contextPath("/api/marketplace");
    }

    private org.springframework.test.web.servlet.ResultActions createProduct(String sku)
            throws Exception {
        return mockMvc.perform(withContext(post(BASE_URL))
                .contentType(MediaType.APPLICATION_JSON)
                .content(productJson(sku)));
    }

    private String productJson(String sku) throws Exception {
        return """
                {
                  "businessId": "%s",
                  "userId": "%s",
                  "nome": "Produto de integração",
                  "descricao": "Produto criado durante teste de integração",
                  "preco": 129.90,
                  "quantidadeEstoque": 15,
                  "sku": "%s"
                }
                """.formatted(BUSINESS_ID, USER_ID, sku);
    }
}
