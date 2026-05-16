package com.omaraliya;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class AppConfig {

    @Bean
    public Task task(
            @Qualifier("assignee") Employee assignee,
            @Qualifier("reviewer") Employee reviewer) {

        Task task = new Task();
        task.setDescription("New feature");
        task.setAssignee(assignee);
        task.setReviewer(reviewer);
        return task;
    }

    @Bean
    @Qualifier("assignee")
    public Employee assignee() {
        Employee e = new Employee();
        e.setName("John Doe");
        e.setPosition("Junior Software Engineer");
        return e;
    }

    @Bean
    @Qualifier("reviewer")
    public Employee reviewer() {
        Employee e = new Employee();
        e.setName("Emily Brown");
        e.setPosition("Senior Software Engineer");
        return e;
    }
}
