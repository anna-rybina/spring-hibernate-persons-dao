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
            // Проверяем, есть ли уже данные
            List<Person> existingPersons = personRepository.findAll();

            if (existingPersons.isEmpty()) {
                // ТОЛЬКО если таблица пуста - добавляем данные
                personRepository.save(new Person("Иван", "Иванов", 25, "+79111234567", "Moscow"));
                personRepository.save(new Person("Петр", "Петров", 30, "+79217654321", "Moscow"));
                personRepository.save(new Person("Анна", "Сидорова", 22, "+79319876543", "SPb"));
                personRepository.save(new Person("Мария", "Смирнова", 35, "+79411223344", "Moscow"));
                personRepository.save(new Person("Алексей", "Кузнецов", 28, "+79515556677", "Kazan"));

                System.out.println("Тестовые данные добавлены в базу");
            } else {
                System.out.println("Данные уже существуют (" + existingPersons.size() + " записей), пропускаем инициализацию");
            }
        };
    }
}