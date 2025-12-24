package com.github.annarybina.hibernatedao.config;

import com.github.annarybina.hibernatedao.entity.Person;
import com.github.annarybina.hibernatedao.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(PersonRepository personRepository) {
        return args -> {
            if (personRepository.findAll().isEmpty()) {
                personRepository.saveAll(List.of(
                        new Person("Иван", "Иванов", 25, "+79111234567", "Moscow"),
                        new Person("Петр", "Петров", 30, "+79217654321", "Moscow"),
                        new Person("Анна", "Сидорова", 22, "+79319876543", "SPb"),
                        new Person("Мария", "Смирнова", 35, "+79411223344", "Moscow"),
                        new Person("Алексей", "Кузнецов", 28, "+79515556677", "Kazan")
                ));
            }
        };
    }
}