package repository;

import model.Product;

import java.util.List;

public interface UserSms {

    void save(Product product);
    void deleteById(Long id);
    Product findById(Long id);
    List<Product> findAll();


}
