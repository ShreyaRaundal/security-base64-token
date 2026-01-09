package com.mgf.securityjwt.Service;

import com.mgf.securityjwt.Entity.Product;
import com.mgf.securityjwt.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private  ProductRepository productRepository;


    public Product create(Product product) {
        return productRepository.save(product);
    }


    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        Optional<Product>optionalProduct=productRepository.findById(id);
        return optionalProduct.get() ;

    }


    public Product update(Long id, Product product) {
        Product existing = getById(id);
        if(existing==null){
            throw new IllegalArgumentException("Product not found");
        }
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        return productRepository.save(existing);
    }

    public void delete(Long id) {

        productRepository.deleteById(id);
    }

    public Product search(String name) {
        return productRepository.searchByName(name);
    }
    public Product buyProduct(Long productId, Integer qty) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQuantity() < qty) {
            throw new RuntimeException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - qty);
        return productRepository.save(product);
    }
}
