package com.web.test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/products")
    public class ProductController {

        @Autowired
        private ProductService service;

        // GET ALL
        @GetMapping
        public List<Product> getAllProducts() {
            return service.getAllProducts();
        }

        // GET BY ID
        @GetMapping("/{id}")
        public Product getProductById(@PathVariable int id) {
            return service.getProductById(id);
        }

        // CREATE
        @PostMapping
        public Product addProduct(@RequestBody Product product) {
            return service.addProduct(product);
        }

        // UPDATE
        @PutMapping("/{id}")
        public Product updateProduct(@PathVariable int id,
                                     @RequestBody Product product) {

            return service.updateProduct(id, product);
        }

        // DELETE
        @DeleteMapping("/{id}")
        public String deleteProduct(@PathVariable int id) {

            boolean deleted = service.deleteProduct(id);

            if (deleted) {
                return "Product Deleted Successfully";
            }

            return "Product Not Found";
        }
    }


