package ru.netology.springHibernateTask.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.springHibernateTask.model.Customer;
import ru.netology.springHibernateTask.repository.CustomerRepository;

import java.util.List;


@RestController
@RequestMapping("/hibernate")
public class HibernateController {

    private final CustomerRepository customerRepository;

    public HibernateController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/products-by-customer")
    public List<Object[]> getProductsByCustomer(@RequestParam String name, @RequestParam String surname) {
        return customerRepository.findOrderDetailsByCustomerNameAndSurname(name, surname);
    }

    @GetMapping("/customers-older-than")
    public List<Customer> getCustomersOlderThan(@RequestParam int age) {
        return customerRepository.findByAgeGreaterThanOrderByAgeDesc(age);
    }
}