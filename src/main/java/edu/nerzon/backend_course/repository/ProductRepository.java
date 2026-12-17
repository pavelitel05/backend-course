package edu.nerzon.backend_course.repository;

import edu.nerzon.backend_course.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameOrderByPriceAsc(String name);

}
