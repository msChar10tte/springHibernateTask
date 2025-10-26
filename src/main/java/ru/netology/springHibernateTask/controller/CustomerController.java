package ru.netology.springHibernateTask.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.netology.springHibernateTask.model.Customer;
import ru.netology.springHibernateTask.repository.CustomerRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/jpa/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer savedCustomer = customerRepository.save(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customerDetails) {
        return customerRepository.findById(id)
                .map(customer -> {
                    customer.setName(customerDetails.getName());
                    customer.setSurname(customerDetails.getSurname());
                    customer.setAge(customerDetails.getAge());
                    customer.setPhoneNumber(customerDetails.getPhoneNumber());
                    customer.setCityOfLiving(customerDetails.getCityOfLiving());
                    // Заказы обновлять здесь не будем, это сложнее и требует отдельной логики
                    Customer updatedCustomer = customerRepository.save(customer);
                    return ResponseEntity.ok(updatedCustomer);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/by-city")
    public List<Customer> getCustomersByCity(@RequestParam String city) {
        return customerRepository.findByCityOfLiving(city);
    }

    @GetMapping("/younger-than")
    public List<Customer> getCustomersYoungerThan(@RequestParam int age) {
        return customerRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    @GetMapping("/by-name-surname")
    public ResponseEntity<Customer> getCustomerByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        Optional<Customer> customer = customerRepository.findByNameAndSurname(name, surname);
        return customer.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/older-than")
    public List<Customer> getCustomersOlderThan(@RequestParam int age) {
        return customerRepository.findByAgeGreaterThanOrderByAgeDesc(age);
    }

    @GetMapping("/products-by-customer")
    public List<Object[]> getProductsByCustomer(@RequestParam String name, @RequestParam String surname) {
        return customerRepository.findOrderDetailsByCustomerNameAndSurname(name, surname);
    }
}