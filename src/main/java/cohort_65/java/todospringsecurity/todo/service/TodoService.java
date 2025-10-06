package cohort_65.java.todospringsecurity.todo.service;

import cohort_65.java.todospringsecurity.todo.dto.TodoCreateDto;
import cohort_65.java.todospringsecurity.todo.dto.TodoDto;

import java.util.List;

public interface TodoService {
    TodoDto createTodo(String username, TodoCreateDto dto);
    TodoDto updateTodo(String id, String username, TodoCreateDto dto);
    void deleteTodo(String id, String username);
    List<TodoDto> getTodosByUser(String username);

    TodoDto toggleDone(String id, String username);
}
