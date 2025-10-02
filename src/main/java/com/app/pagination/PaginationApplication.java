package com.app.pagination;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PaginationApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaginationApplication.class, args);
	}

    @Bean
    CommandLineRunner run(UserRepository repo) {
        return args -> {
            repo.save(new User("John Doe", "john@example.com"));
            repo.save(new User("Emma Watson", "emma@example.com"));
            repo.save(new User("Chris Evans", "chris@example.com"));
            repo.save(new User("Tony Stark", "tony@stark.com"));
            repo.save(new User("Steve Rogers", "steve@avengers.com"));
            repo.save(new User("Natasha Romanoff", "natasha@shield.com"));
            repo.save(new User("Bruce Banner", "bruce@hulk.com"));
            repo.save(new User("Clint Barton", "clint@shield.com"));
            repo.save(new User("Peter Parker", "peter@spiderman.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));
            repo.save(new User("Wanda Maximoff", "wanda@marvel.com"));

        };
    }

}
