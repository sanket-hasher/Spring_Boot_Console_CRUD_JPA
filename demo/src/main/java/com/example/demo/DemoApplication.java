package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	@Bean
    CommandLineRunner run(UserBaseService service) {
        return args -> {
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n===== USERBASE CRUD MENU =====");
                System.out.println("1. Add User");
                System.out.println("2. View User by ID");
                System.out.println("3. View All Users");
                System.out.println("4. Update User");
                System.out.println("5. Delete User");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter password: ");
                        String password = sc.nextLine();
                        service.addUser(name, email, password);
                        System.out.println("User added successfully!");
                    }
                    case 2 -> {
                        System.out.print("Enter User ID: ");
                        Long id = sc.nextLong();
                        UserBase user = service.getUserById(id);
                        System.out.println(user != null ? user : " User not found!");
                    }
                    case 3 -> {
                        List<UserBase> users = service.getAllUsers();
                        users.forEach(System.out::println);
                    }
                    case 4 -> {
                        System.out.print("Enter User ID to update: ");
                        Long id = sc.nextLong(); sc.nextLine();
                        System.out.print("New name: ");
                        String name = sc.nextLine();
                        System.out.print("New email: ");
                        String email = sc.nextLine();
                        System.out.print("New password: ");
                        String password = sc.nextLine();
                        service.updateUser(id, name, email, password);
                        System.out.println(" User updated!");
                    }
                    case 5 -> {
                        System.out.print("Enter User ID to delete: ");
                        Long id = sc.nextLong();
                        service.deleteUser(id);
                        System.out.println("User deleted!");
                    }
                    case 0 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice!");
                }
            } while (choice != 0);

            sc.close();
        };
    }

}
