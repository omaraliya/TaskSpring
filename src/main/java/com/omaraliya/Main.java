package com.omaraliya;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(AppConfig.class);

        Task task = context.getBean(Task.class);

        System.out.println("Task: " + task.getDescription());
        System.out.println("Assignee: " + task.getAssignee().getName());
        System.out.println("Reviewer: " + task.getReviewer().getName());
    }
}
