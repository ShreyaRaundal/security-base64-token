package com.mgf.securityjwt.Repository;

import com.mgf.securityjwt.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    @Query(value = "SELECT * FROM products WHERE name = ?", nativeQuery = true)
    Product searchByName(String name);


}
