package com.enset.jee.jpa;

import com.enset.jee.jpa.entities.Product;
import com.enset.jee.jpa.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class TpOrmJpaHibernateSpringDataApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpOrmJpaHibernateSpringDataApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {

            // 1. Ajouter des produits
            productRepository.save(new Product(null, "Ordinateur portable", 750.50, 10));
            productRepository.save(new Product(null, "Souris sans fil", 15.99, 100));
            productRepository.save(new Product(null, "Clavier mécanique", 89.90, 30));
            productRepository.save(new Product(null, "Écran 27 pouces", 230.00, 5));

            // 2. Consulter tous les produits
            System.out.println("\n===== Liste de tous les produits =====");
            List<Product> products = productRepository.findAll();
            products.forEach(System.out::println);

            // 3. Consulter un produit par son id
            System.out.println("\n===== Consultation du produit id=1 =====");
            Optional<Product> p1 = productRepository.findById(1L);
            p1.ifPresentOrElse(
                    System.out::println,
                    () -> System.out.println("Produit non trouvé")
            );

            // 4. Chercher des produits
            System.out.println("\n===== Recherche par nom contenant 'Clavier' =====");
            productRepository.findByNameContains("Clavier").forEach(System.out::println);

            System.out.println("\n===== Recherche des produits avec prix > 50 =====");
            productRepository.findByPriceGreaterThan(50).forEach(System.out::println);

            // 5. Mettre à jour un produit
            System.out.println("\n===== Mise à jour du produit id=1 =====");
            Product product = productRepository.findById(1L).orElse(null);
            if (product != null) {
                product.setPrice(699.99);
                product.setQuantity(8);
                productRepository.save(product);
                System.out.println("Produit mis à jour : " + product);
            }

            // 6. Supprimer un produit
            System.out.println("\n===== Suppression du produit id=2 =====");
            productRepository.deleteById(2L);
            System.out.println("Nombre de produits restants : " + productRepository.count());
        };
    }
}
