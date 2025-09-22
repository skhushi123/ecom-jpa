package com.ecommerce.config;

import com.ecommerce.entity.Customer;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.CustomerRepository;
import com.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create sample products
        if (productRepository.count() == 0) {
            Product product1 = new Product("iPhone 14", "Latest Apple smartphone",
                    new BigDecimal("999.99"), 50, "Electronics");
            product1.setImageUrl("https://example.com/iphone14.jpg");

            Product product2 = new Product("MacBook Pro", "Apple laptop for professionals",
                    new BigDecimal("1999.99"), 25, "Electronics");
            product2.setImageUrl("https://example.com/macbook.jpg");

            Product product3 = new Product("Coffee Mug", "Ceramic coffee mug",
                    new BigDecimal("15.99"), 100, "Home");
            product3.setImageUrl("https://example.com/mug.jpg");

            productRepository.save(product1);
            productRepository.save(product2);
            productRepository.save(product3);
        }

        // Create sample customer
        if (customerRepository.count() == 0) {
            Customer customer = new Customer("John", "Doe", "john.doe@example.com",
                    passwordEncoder.encode("password123"));
            customer.setPhone("123-456-7890");
            customer.setAddress("123 Main St, City, Country");

            customerRepository.save(customer);
        }
    }
}