package com.web.test;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {
    private final List<Product> productList = new ArrayList<>();

    public ProductRepository() {
        productList.add(new Product(1, "Laptop", 50000));
        productList.add(new Product(2, "Mobile", 20000));
        productList.add(new Product(3, "Mouse", 500));
    }

    // Get All
    public List<Product> findAll() {
        return productList;
    }

    // Get By Id
    public Product findById(int id) {
        for (Product product : productList) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    // Save
    public Product save(Product product) {
        productList.add(product);
        return product;
    }

    // Update
    public Product update(int id, Product newProduct) {

        Product product = findById(id);

        if (product != null) {
            product.setName(newProduct.getName());
            product.setPrice(newProduct.getPrice());
            return product;
        }

        return null;
    }

    // Delete
    public boolean delete(int id) {

        Product product = findById(id);

        if (product != null) {
            productList.remove(product);
            return true;
        }

        return false;
    }
}
