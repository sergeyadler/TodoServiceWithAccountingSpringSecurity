package cohort_65.java.todospringsecurity.todo.dto;

import lombok.Data;

@Data
public class TodoDto {
    String id;
    String title;
    String description;
    boolean done;
}
