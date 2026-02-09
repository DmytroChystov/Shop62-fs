package model;

import java.util.ArrayList;
import java.util.List;

public abstract class ProductRepository implements InMemoryProductRepository {

    private final List<Product> storge = new ArrayList<>();


    @Override
    public void save(Product product) {
        storge.add(product);
    }

    @Override
    public void deleteById(Long id) {
        storge.removeIf(product -> product.getId().equals(id));
    }

    @Override
    public Product finById(Long id) {
        for (Product product : storge) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        return null;
    }

    public abstract Product findById(Long id);

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storge);
    }
}
