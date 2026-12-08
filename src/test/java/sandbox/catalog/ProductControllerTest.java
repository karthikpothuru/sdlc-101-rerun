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
                .andExpect(jsonPath("$.items[0].status").value("ACTIVE"))
                .andExpect(jsonPath("$.items[1].id").value(20))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(2))
                .andExpect(jsonPath("$.total").value(3));
    }

    @Test
    void filtersActiveProductsBeforePagingAndPreservesFilteredTotal() throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader")
                        .param("status", "ACTIVE").param("page", "1").param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].id").value(30))
                .andExpect(jsonPath("$.items[0].status").value("ACTIVE"))
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.size").value(1))
                .andExpect(jsonPath("$.total").value(2));
    }

    @Test
    void filtersDiscontinuedProducts() throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader")
                        .param("status", "DISCONTINUED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].id").value(20))
                .andExpect(jsonPath("$.items[0].status").value("DISCONTINUED"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.total").value(1));
    }

    @Test
    void returnsEmptyPageWhenValidFilterHasNoItemsOnRequestedPage() throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader")
                        .param("status", "ACTIVE").param("page", "2").param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(0))
                .andExpect(jsonPath("$.page").value(2))
                .andExpect(jsonPath("$.size").value(1))
                .andExpect(jsonPath("$.total").value(2));
    }

    @Test
    void rejectsInvalidPaginationWithExistingErrorFormat() throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader").param("size", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("INVALID_REQUEST"));
    }

    @Test
    void rejectsBlankStatusWithExistingErrorFormat() throws Exception {
        assertInvalidStatus("");
        assertInvalidStatus(" ");
    }

    @Test
    void rejectsLowercaseAndUnknownStatusesWithExistingErrorFormat() throws Exception {
        assertInvalidStatus("active");
        assertInvalidStatus("UNKNOWN");
    }

    @Test
    void rejectsRequestsWithoutReadPermission() throws Exception {
        mvc.perform(get("/v1/products").param("status", "UNKNOWN"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.error").value("FORBIDDEN"));
    }

    private void assertInvalidStatus(String statusValue) throws Exception {
        mvc.perform(get("/v1/products").header("X-Catalog-Role", "reader").param("status", statusValue))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("INVALID_REQUEST"));
    }
}
