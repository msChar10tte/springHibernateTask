package ru.netology.springHibernateTask.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.springHibernateTask.model.Customer;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("SELECT c FROM Customer c WHERE c.cityOfLiving = :city")
    List<Customer> getCustomersByCityOfLiving(@Param("city") String cityOfLiving);

    @Query("SELECT c FROM Customer c WHERE c.age < :age ORDER BY c.age ASC")
    List<Customer> getCustomersYoungerThan(@Param("age") int age);

    @Query("SELECT c FROM Customer c WHERE c.name = :name AND c.surname = :surname")
    Optional<Customer> getCustomerByNameAndSurname(@Param("name") String name, @Param("surname") String surname);

    @Query("SELECT c FROM Customer c WHERE c.age > :age ORDER BY c.age DESC")
    List<Customer> getCustomersOlderThan(@Param("age") int age);

    @Query("SELECT o.productName, o.amount FROM Order o WHERE o.customer.name = :name AND o.customer.surname = :surname")
    List<Object[]> findOrderDetailsByCustomerNameAndSurname(@Param("name") String name, @Param("surname") String surname);
}