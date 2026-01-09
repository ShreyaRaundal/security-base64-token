package com.mgf.securityjwt.Controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mgf.securityjwt.Entity.Product;
import com.mgf.securityjwt.Service.ProductService;
import com.mgf.securityjwt.annotation.MFS;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger log =
            LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    // CREATE
//    POST /api/products
    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    // READ ALL
//    GET /api/products
    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }

    // READ BY ID
//    GET /api/products/1
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    // UPDATE
//    PUT /api/products/1
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product product) {
        return productService.update(id, product);
    }

    // DELETE
//    DELETE /api/products/1
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        productService.delete(id);
        return "Product deleted successfully";
    }

    // SEARCH (NO TOKEN)
//    GET http://localhost:8080/api/products/search?name=Keyboard
    @GetMapping("/search")
    public Product search(@RequestParam String name) {
        return productService.search(name);
    }

    //BUY (TOKEN REQUIRED)
//    http://localhost:8080/api/products/buy?productId=1&quantity=2
    @PostMapping("/buy")
    @MFS
    public Product buy(@RequestParam Long productId,
                       @RequestParam Integer quantity) {

        log.info("Buying product id={} quantity={}", productId, quantity);
        return productService.buyProduct(productId, quantity);
    }
}
