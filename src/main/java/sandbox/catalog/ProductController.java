package sandbox.catalog;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ProductController {
    private final ProductCatalog catalog;

    ProductController(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/v1/products")
    ResponseEntity<?> list(
            @RequestHeader(name = "X-Catalog-Role", required = false) String role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String status) {
        if (!"reader".equals(role)) {
            return ResponseEntity.status(403).body(Map.of("error", "FORBIDDEN"));
        }
        if (page < 0 || size < 1 || size > 100) {
            return invalidRequest();
        }
        ProductCatalog.Status statusFilter = null;
        if (status != null) {
            if ("ACTIVE".equals(status)) {
                statusFilter = ProductCatalog.Status.ACTIVE;
            } else if ("DISCONTINUED".equals(status)) {
                statusFilter = ProductCatalog.Status.DISCONTINUED;
            } else {
                return invalidRequest();
            }
        }
        return ResponseEntity.ok(catalog.list(page, size, statusFilter));
    }

    private ResponseEntity<Map<String, String>> invalidRequest() {
        return ResponseEntity.badRequest().body(Map.of("error", "INVALID_REQUEST"));
    }
}
