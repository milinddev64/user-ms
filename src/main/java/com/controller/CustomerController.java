package com.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Customer;
import com.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * GET endpoint to retrieve all customers.
     * Accessible via: GET /api/customers/getCustomers
     * @return A ResponseEntity containing a list of Customer objects and HTTP status.
     */
    @GetMapping("/getCustomers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    /**
     * GET endpoint to retrieve a customer by ID.
     * Accessible via: GET /api/customers/{id}
     * @param id The ID of the customer to retrieve.
     * @return A ResponseEntity containing the Customer object and HTTP status, or NOT_FOUND.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        return customer.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * POST endpoint to create a new customer.
     * Accessible via: POST /api/customers/add
     * @param customer The Customer object to be created (from request body).
     * @return A ResponseEntity containing the created Customer object and HTTP status CREATED.
     */
    @PostMapping("/add")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer createdCustomer = customerService.createCustomer(customer);
        return new ResponseEntity<>(createdCustomer, HttpStatus.CREATED);
    }

    /**
     * PUT endpoint to update an existing customer.
     * Accessible via: PUT /api/customers/{id}
     * @param id The ID of the customer to update.
     * @param customerDetails The Customer object with updated details (from request body).
     * @return A ResponseEntity containing the updated Customer object and HTTP status, or NOT_FOUND.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customerDetails) {
        Customer updatedCustomer = customerService.updateCustomer(id, customerDetails);
        if (updatedCustomer != null) {
            return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * DELETE endpoint to delete a customer by ID.
     * Accessible via: DELETE /api/customers/{id}
     * @param id The ID of the customer to delete.
     * @return A ResponseEntity with HTTP status NO_CONTENT if successful, or NOT_FOUND.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteCustomer(@PathVariable Long id) {
        try {
            customerService.deleteCustomer(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Customer not found or other error
        }
    }
}
