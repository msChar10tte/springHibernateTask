package ru.netology.springHibernateTask.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import ru.netology.springHibernateTask.model.Customer;
import ru.netology.springHibernateTask.model.Order;

import java.util.List;

@Repository
public class CustomerRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void saveCustomer(Customer customer) {
        entityManager.persist(customer);
    }

    @Transactional
    public void saveOrder(Order order) {
        entityManager.persist(order);
    }

    public List<Object[]> getProductNamesByCustomerNameAndSurname(String name, String surname) {
        return entityManager.createQuery(
                        "SELECT o.productName, o.amount FROM Order o WHERE o.customer.name = :name AND o.customer.surname = :surname", Object[].class)
                .setParameter("name", name)
                .setParameter("surname", surname)
                .getResultList();
    }

    public List<Customer> getCustomersOlderThan(int age) {
        return entityManager.createQuery(
                        "SELECT c FROM Customer c WHERE c.age > :age ORDER BY c.age DESC", Customer.class)
                .setParameter("age", age)
                .getResultList();
    }
}