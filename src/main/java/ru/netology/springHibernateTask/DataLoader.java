package ru.netology.springHibernateTask;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.netology.springHibernateTask.model.Person;
import ru.netology.springHibernateTask.repository.PersonRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final PersonRepository personRepository;

    public DataLoader(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        Person p1 = Person.builder()
                .name("Ivan")
                .surname("Ivanov")
                .age(30)
                .phoneNumber("123-456-7890")
                .cityOfLiving("Moscow")
                .build();
        personRepository.save(p1);

        Person p2 = Person.builder()
                .name("Petr")
                .surname("Petrov")
                .age(25)
                .phoneNumber("098-765-4321")
                .cityOfLiving("St. Petersburg")
                .build();
        personRepository.save(p2);

        Person p3 = Person.builder()
                .name("Anna")
                .surname("Sidorova")
                .age(35)
                .phoneNumber("111-222-3333")
                .cityOfLiving("Moscow")
                .build();
        personRepository.save(p3);

        System.out.println("Test data loaded.");
    }
}