package org.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class TaskExecutor {

  private final Task task;

  public TaskExecutor(Task task) {
    this.task = task;
  }

  public void executeTask() {
    System.out.printf("Execute task with name %s, total seconds  %s%n",
            task.getName(),
            task.getDuration());
  }
}
