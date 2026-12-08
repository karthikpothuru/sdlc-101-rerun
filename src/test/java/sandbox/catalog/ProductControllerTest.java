package sandbox.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProductControllerTest {
    private final MockMvc mvc =
            MockMvcBuilders.standaloneSetup(new ProductController(new ProductCatalog())).build();

    @Test
    void listsAllProductsInIdOrder() throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader").param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(2))
                .andExpect(jsonPath("$.items[0].id").value(10))
                .andExpect(jsonPath("$.items[1].id").value(20))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(2))
                .andExpect(jsonPath("$.total").value(3));
    }

    @Test
    void rejectsInvalidPaginationWithExistingErrorFormat() throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader").param("size", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("INVALID_REQUEST"));
    }

    @Test
    void rejectsRequestsWithoutReadPermission() throws Exception {
        mvc.perform(get("/v1/products"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.error").value("FORBIDDEN"));
    }
}
