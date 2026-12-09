package org.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Task {
  private final String name;
  private final Long duration;

  public Task() {
    this.name = "task";
    this.duration = 60L;
  }

  @Override
  public String toString() {
    return "Task{" +
            "name='" + name + '\'' +
            ", duration=" + duration +
            '}';
  }

  public Long getDuration() {
    return duration;
  }

  public String getName() {
    return name;
  }
}
