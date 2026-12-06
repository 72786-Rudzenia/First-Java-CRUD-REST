package com.vistula.First_Java_CRUD_REST;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllOrFilter(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(customerRepository.searchByName(name.trim()));
        }
        return ResponseEntity.ok(customerRepository.findAll());
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalCustomers", customerRepository.count());
        stats.put("contributorStudentId", "73500");
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Customer customer) {
        if (customer == null || isBlank(customer.getFirstName()) || isBlank(customer.getLastName()) || isBlank(customer.getEmail())) {
            return ResponseEntity.badRequest().body("firstName, lastName, and email are required");
        }
        customer.setId(null);
        customer.setFirstName(customer.getFirstName().trim());
        customer.setLastName(customer.getLastName().trim());
        customer.setEmail(customer.getEmail().trim());
        Customer saved = customerRepository.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Customer updated) {
        if (updated == null || isBlank(updated.getFirstName()) || isBlank(updated.getLastName()) || isBlank(updated.getEmail())) {
            return ResponseEntity.badRequest().body("firstName, lastName, and email are required");
        }
        return customerRepository.findById(id)
                .map(existing -> {
                    existing.setFirstName(updated.getFirstName().trim());
                    existing.setLastName(updated.getLastName().trim());
                    existing.setEmail(updated.getEmail().trim());
                    return ResponseEntity.ok(customerRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!customerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        customerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
