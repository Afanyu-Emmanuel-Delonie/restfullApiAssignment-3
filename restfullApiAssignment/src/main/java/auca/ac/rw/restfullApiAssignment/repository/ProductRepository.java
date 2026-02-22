package auca.ac.rw.restfullApiAssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import auca.ac.rw.restfullApiAssignment.modal.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
    boolean existsByName(String name);
}
