package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
  public static void main(String[] args) {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("org.example");
    Task task = context.getBean(Task.class);

    TaskExecutor taskExecutor = context.getBean(TaskExecutor.class);
    taskExecutor.executeTask();
  }
}
