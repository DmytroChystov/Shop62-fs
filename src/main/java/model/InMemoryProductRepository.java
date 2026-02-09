package model;

import java.util.List;

public interface InMemoryProductRepository {

    void save(Product product);
    void deleteById(Long id);
    Product finById(Long id);
    List<Product> findAll();
}
