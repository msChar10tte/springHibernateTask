package ru.netology.springHibernateTask;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.netology.springHibernateTask.model.Customer;
import ru.netology.springHibernateTask.model.Order;
import ru.netology.springHibernateTask.repository.CustomerRepository;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    public DataLoader(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        Customer customer1 = Customer.builder()
                .name("Alexey")
                .surname("Smirnov")
                .age(30)
                .phoneNumber("9001234567")
                .build();
        customerRepository.saveCustomer(customer1);

        Customer customer2 = Customer.builder()
                .name("Maria")
                .surname("Ivanova")
                .age(25)
                .phoneNumber("9017654321")
                .build();
        customerRepository.saveCustomer(customer2);

        Customer customer3 = Customer.builder()
                .name("Ivan")
                .surname("Petrov")
                .age(40)
                .phoneNumber("9021112233")
                .build();
        customerRepository.saveCustomer(customer3);

        Order order1 = Order.builder()
                .date(LocalDate.of(2023, 1, 15))
                .productName("Laptop")
                .amount(1)
                .customer(customer1)
                .build();
        customerRepository.saveOrder(order1);

        Order order2 = Order.builder()
                .date(LocalDate.of(2023, 2, 20))
                .productName("Mouse")
                .amount(2)
                .customer(customer1)
                .build();
        customerRepository.saveOrder(order2);

        Order order3 = Order.builder()
                .date(LocalDate.of(2023, 3, 10))
                .productName("Keyboard")
                .amount(1)
                .customer(customer2)
                .build();
        customerRepository.saveOrder(order3);

        Order order4 = Order.builder()
                .date(LocalDate.of(2023, 4, 5))
                .productName("Monitor")
                .amount(1)
                .customer(customer3)
                .build();
        customerRepository.saveOrder(order4);

        System.out.println("Test data loaded for Hibernate DAO task.");
    }
}