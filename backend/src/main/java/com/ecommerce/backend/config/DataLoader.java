package com.ecommerce.backend.config;

import org.springframework.context.annotation.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.model.User;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.repository.UserRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(UserRepository repo, PasswordEncoder encoder, ProductRepository productRepo) {
        return args -> {

            if (repo.count() == 0) {
               repo.save(new User(null, "admin", encoder.encode("admin123"), "ROLE_ADMIN"));
repo.save(new User(null, "user", encoder.encode("user123"), "ROLE_USER"));
            }

         if (productRepo.count() == 0) {
    productRepo.save(new Product(
            null,
            "Apple smartphone",
            "https://m.media-amazon.com/images/I/61cwywLZR-L._SX679_.jpg",
            "iPhone 15",
            79999.0));

    productRepo.save(new Product(
            null,
            "Latest Samsung flagship",
            "https://m.media-amazon.com/images/I/71SGl7xwR-L._SX679_.jpg",
            "Samsung Galaxy S24",
            74999.0));

    productRepo.save(new Product(
            null,
            "Noise cancelling headphones",
            "https://m.media-amazon.com/images/I/61vJtKBn3QL._SX679_.jpg",
            "Sony WH-1000XM5",
            29999.0));

    productRepo.save(new Product(
            null,
            "Premium ultrabook laptop",
            "https://m.media-amazon.com/images/I/71f5Eu5lJSL._SX679_.jpg",
            "Dell XPS 13",
            119999.0));

    productRepo.save(new Product(
            null,
            "Smart fitness watch",
            "https://m.media-amazon.com/images/I/71l7c+6tKHL._SX679_.jpg",
            "Apple Watch Series 9",
            45999.0));
}
            
        };
    }
}