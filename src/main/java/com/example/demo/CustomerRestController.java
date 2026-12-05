package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//This class gets  HTTP requests and responds with JSON data
@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {
    private final CustomerRepository repository;
    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers/statistics
    // Returns the total number of customers and the contributor student id
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> result = new HashMap<>();
        result.put("totalCustomers", repository.count());
        result.put("contributorStudentId", "73686");
        return result;
    }

    // GET /api/customers
    // Returns all customers, or only the one which match the name
    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    // GET /api/customers/5
    // Returns one customer by id or 404 if there is no customer with that id
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        Customer customer = repository.findById(id).orElse(null);
        if (customer == null) {
            return ResponseEntity.notFound().build();      //404
        }
        return ResponseEntity.ok(customer);                //200
    }

    // POST /api/customers
    // Creates a new customer from the JSON in the request body
    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer body) {
        if (body.getFirstName() == null || body.getFirstName().isBlank()
                || body.getLastName() == null || body.getLastName().isBlank()) {
            return ResponseEntity.badRequest().build();    // 400
        }
        Customer saved = repository.save(
                new Customer(body.getFirstName(), body.getLastName(), body.getEmail()));
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);   //201
    }

    // PUT /api/customers/5
    // Updates the customer with this id or returns 404 if it doesnt exist
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer body) {
        Customer customer = repository.findById(id).orElse(null);
        if (customer == null) {
            return ResponseEntity.notFound().build();      //404
        }
        if (body.getFirstName() == null || body.getFirstName().isBlank()
                || body.getLastName() == null || body.getLastName().isBlank()) {
            return ResponseEntity.badRequest().build();    //400
        }
        customer.setFirstName(body.getFirstName());
        customer.setLastName(body.getLastName());
        customer.setEmail(body.getEmail());
        repository.save(customer);
        return ResponseEntity.ok(customer);                //200
    }

    // DELETE /api/customers/5
    // Deletes the customer with this id or returns 404 if it doesnt exist
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();      //404
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();         //204
    }
}
