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
    List<Customer> findByCityOfLiving(String cityOfLiving);

    List<Customer> findByAgeLessThanOrderByAgeAsc(int age);

    Optional<Customer> findByNameAndSurname(String name, String surname);

    List<Customer> findByAgeGreaterThanOrderByAgeDesc(int age);

    @Query("SELECT o.productName, o.amount FROM Order o WHERE o.customer.name = :name AND o.customer.surname = :surname")
    List<Object[]> findOrderDetailsByCustomerNameAndSurname(@Param("name") String name, @Param("surname") String surname);
}