package com.enset.jee.jpa.repositories;


import com.enset.jee.jpa.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Recherche par nom contenant un mot-clé
    List<Product> findByNameContains(String keyword);

    // Recherche par prix supérieur à une valeur
    List<Product> findByPriceGreaterThan(double price);

    // Recherche par quantité inférieure à une valeur (ex: stock faible)
    List<Product> findByQuantityLessThan(int quantity);
}