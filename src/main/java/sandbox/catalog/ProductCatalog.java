package sandbox.catalog;

import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
class ProductCatalog {
    private final List<Product> products = List.of(
            new Product(30, "Desk", Status.ACTIVE),
            new Product(20, "Lamp", Status.DISCONTINUED),
            new Product(10, "Chair", Status.ACTIVE));

    ProductPage list(int page, int size) {
        var items = products.stream()
                .sorted(Comparator.comparingInt(Product::id))
                .skip((long) page * size)
                .limit(size)
                .toList();
        return new ProductPage(items, page, size, products.size());
    }

    enum Status { ACTIVE, DISCONTINUED }

    record Product(int id, String name, Status status) {}

    record ProductPage(List<Product> items, int page, int size, long total) {}
}
