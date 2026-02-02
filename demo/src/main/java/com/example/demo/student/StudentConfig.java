package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(StudentRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                Student sravya = new Student(
                        "Sravya",
                        "sravyagwarty@gmail.com",
                        LocalDate.of(2000, Month.OCTOBER, 17)
                );

                Student hemanth = new Student(
                        "Hemanth",
                        "hemanthgwarty@gmail.com",
                        LocalDate.of(1999, Month.MARCH, 26)
                );

                Student vamsi = new Student(
                        "Vamsi",
                        "vamsigwarty@gmail.com",
                        LocalDate.of(1999, Month.MARCH, 12)
                );

                repository.saveAll(List.of(sravya, hemanth, vamsi));
            }
        };
    }
}
