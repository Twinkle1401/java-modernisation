package com.hackathon.taskmanager.config;

import com.hackathon.taskmanager.model.*;
import com.hackathon.taskmanager.repository.ProjectRepository;
import com.hackathon.taskmanager.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(TaskRepository taskRepository, ProjectRepository projectRepository) {
        return args -> {
            if (taskRepository.count() > 0) {
                return;
            }
            // Seed tasks
            Task task1 = new Task();
            task1.setTitle("Set up CI/CD pipeline");
            task1.setDescription("Configure GitHub Actions for automated build and deployment");
            task1.setStatus(TaskStatus.IN_PROGRESS);
            task1.setPriority(TaskPriority.HIGH);
            task1.setAssignedTo("alice@example.com");
            taskRepository.save(task1);

            Task task2 = new Task();
            task2.setTitle("Write unit tests for user service");
            task2.setDescription("Achieve 80% code coverage on the user service module");
            task2.setStatus(TaskStatus.TODO);
            task2.setPriority(TaskPriority.MEDIUM);
            task2.setAssignedTo("bob@example.com");
            taskRepository.save(task2);

            Task task3 = new Task();
            task3.setTitle("Fix authentication bug");
            task3.setDescription("JWT token not refreshing properly after expiry");
            task3.setStatus(TaskStatus.TODO);
            task3.setPriority(TaskPriority.CRITICAL);
            task3.setAssignedTo("alice@example.com");
            taskRepository.save(task3);

            Task task4 = new Task();
            task4.setTitle("Update API documentation");
            task4.setDescription("Add OpenAPI specs for new endpoints");
            task4.setStatus(TaskStatus.DONE);
            task4.setPriority(TaskPriority.LOW);
            task4.setAssignedTo("charlie@example.com");
            taskRepository.save(task4);

            // Seed project
            Project project = new Project();
            project.setName("Hackathon 2026");
            project.setDescription("Main hackathon project for team collaboration");
            projectRepository.save(project);

            System.out.println("=== Sample data loaded successfully ===");
        };
    }
}
