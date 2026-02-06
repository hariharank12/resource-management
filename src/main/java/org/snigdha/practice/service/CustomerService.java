package org.snigdha.practice.service;

import org.snigdha.practice.dto.CustomerDto;
import org.snigdha.practice.entity.Customer;
import org.snigdha.practice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class that handles business logic for Customer entity operations.
 * This service acts as an intermediary layer between the controller and repository,
 * providing CRUD (Create, Read, Update, Delete) operations for customers.
 * 
 * @author Snigdha
 * @version 1.0
 * @since 2026-01-31
 */
@Service
public class CustomerService {
    
    /**
     * Repository for accessing customer data from the database.
     * Injected via constructor dependency injection.
     */
    private final CustomerRepository customerRepository;
    
    /**
     * Constructor for CustomerService.
     * Uses constructor-based dependency injection to initialize the CustomerRepository.
     * 
     * @param customerRepository the repository for customer data access
     */
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    /**
     * Creates and saves a new customer to the database.
     * Converts the CustomerDto to a Customer entity and persists it.
     * 
     * @param customerDto the data transfer object containing customer information
     * @return the saved Customer entity with generated ID
     */
    public Customer saveCustomer(CustomerDto customerDto) {
        // Create a new Customer entity
        Customer customer = new Customer();
        // Map DTO fields to entity
        customer.setFruitName(customerDto.getFruitName());
        customer.setVegetableName(customerDto.getVegetableName());
        
        // Persist to database and return the saved entity
        return customerRepository.save(customer);
    }
    
    /**
     * Retrieves all customers from the database.
     * 
     * @return a list of all Customer entities, empty list if no customers exist
     */
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    /**
     * Retrieves a customer by their unique identifier.
     * 
     * @param id the unique identifier of the customer
     * @return an Optional containing the Customer if found, empty Optional otherwise
     */
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    
    /**
     * Updates an existing customer's information.
     * Finds the customer by ID and updates their fruit and vegetable preferences.
     * 
     * @param id the unique identifier of the customer to update
     * @param customerDto the data transfer object containing updated customer information
     * @return the updated Customer entity
     * @throws RuntimeException if no customer exists with the given ID
     */
    public Customer updateCustomer(Long id, CustomerDto customerDto) {
        // Fetch the existing customer or throw exception if not found
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        
        // Update customer fields
        customer.setFruitName(customerDto.getFruitName());
        customer.setVegetableName(customerDto.getVegetableName());
        
        // Save and return the updated entity
        return customerRepository.save(customer);
    }
    
    /**
     * Deletes a customer from the database by their unique identifier.
     * Verifies the customer exists before attempting deletion.
     * 
     * @param id the unique identifier of the customer to delete
     * @throws RuntimeException if no customer exists with the given ID
     */
    public void deleteCustomer(Long id) {
        // Check if customer exists before deletion
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        // Delete the customer
        customerRepository.deleteById(id);
    }
}
