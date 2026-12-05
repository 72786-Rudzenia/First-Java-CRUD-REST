package com.vistula.First_Java_CRUD_REST;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initCustomers(CustomerRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Customer("John", "Doe", "john.doe@example.com"));
                repository.save(new Customer("Anna", "Nowak", "anna.nowak@example.com"));
                repository.save(new Customer("Piotr", "Kowalski", "piotr.kowalski@example.com"));
            }
        };
    }
}