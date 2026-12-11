package org.example.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;
import java.util.Map;

@Controller
public class ProductResolver {

    // Имитация базы данных
    private final Map<String, Product> productDB = Map.of(
            "P001", new Product("P001", "Ноутбук", 1200.0),
            "P002", new Product("P002", "Смартфон", 800.0)
    );

    @QueryMapping
    public Product getProductById(@Argument String id) {
        return productDB.get(id);
    }

    @QueryMapping
    public List<Product> getAllProducts() {
        return List.copyOf(productDB.values());
    }
}
