package ru.netology.springHibernateTask;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.netology.springHibernateTask.model.Customer;
import ru.netology.springHibernateTask.model.Order;
import ru.netology.springHibernateTask.repository.CustomerRepository;
import ru.netology.springHibernateTask.repository.OrderRepository;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public DataLoader(CustomerRepository customerRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        customerRepository.deleteAll();
        orderRepository.deleteAll();

        Customer customer1 = Customer.builder()
                .name("Alexey")
                .surname("Smirnov")
                .age(30)
                .phoneNumber("9001234567")
                .cityOfLiving("Moscow")
                .build();
        customerRepository.save(customer1);

        Customer customer2 = Customer.builder()
                .name("Maria")
                .surname("Ivanova")
                .age(25)
                .phoneNumber("9017654321")
                .cityOfLiving("St. Petersburg")
                .build();
        customerRepository.save(customer2);

        Customer customer3 = Customer.builder()
                .name("Ivan")
                .surname("Petrov")
                .age(40)
                .phoneNumber("9021112233")
                .cityOfLiving("Moscow")
                .build();
        customerRepository.save(customer3);

        Customer customer4 = Customer.builder()
                .name("Olga")
                .surname("Sidorova")
                .age(22)
                .phoneNumber("9034445566")
                .cityOfLiving("Kazan")
                .build();
        customerRepository.save(customer4);


        Order order1 = Order.builder()
                .date(LocalDate.of(2023, 1, 15))
                .productName("Laptop")
                .amount(1)
                .customer(customer1)
                .build();
        orderRepository.save(order1);

        Order order2 = Order.builder()
                .date(LocalDate.of(2023, 2, 20))
                .productName("Mouse")
                .amount(2)
                .customer(customer1)
                .build();
        orderRepository.save(order2);

        Order order3 = Order.builder()
                .date(LocalDate.of(2023, 3, 10))
                .productName("Keyboard")
                .amount(1)
                .customer(customer2)
                .build();
        orderRepository.save(order3);

        Order order4 = Order.builder()
                .date(LocalDate.of(2023, 4, 5))
                .productName("Monitor")
                .amount(1)
                .customer(customer3)
                .build();
        orderRepository.save(order4);

        System.out.println("Test data loaded for JPA Repository task.");
    }
}