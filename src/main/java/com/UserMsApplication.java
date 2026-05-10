package com;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import com.entity.User;
import com.repository.UserRepository;

@SpringBootApplication
public class UserMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserMsApplication.class, args);
	}

	@Bean
	@Profile("dev")
	CommandLineRunner initDatabase(UserRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				User u1 = new User();
				u1.setFirstName("Alice");
				u1.setLastName("Smith");
				u1.setEmail("alice@example.com");
				u1.setPhone("+1-555-0101");
				u1.setAge(28);

				User u2 = new User();
				u2.setFirstName("Bob");
				u2.setLastName("Johnson");
				u2.setEmail("bob@example.com");
				u2.setPhone("+1-555-0102");
				u2.setAge(35);

				User u3 = new User();
				u3.setFirstName("Charlie");
				u3.setLastName("Brown");
				u3.setEmail("charlie@example.com");
				u3.setPhone("+1-555-0103");
				u3.setAge(42);

				repository.saveAll(List.of(u1, u2, u3));
				System.out.println("Database seeded with test users!");
			}
		};
	}
}
