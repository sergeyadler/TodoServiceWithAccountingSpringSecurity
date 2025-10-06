package cohort_65.java.todospringsecurity.todo.controller;

import cohort_65.java.todospringsecurity.todo.dto.TodoCreateDto;
import cohort_65.java.todospringsecurity.todo.dto.TodoDto;
import cohort_65.java.todospringsecurity.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;
    @GetMapping
    public List<TodoDto> getTodos(Authentication auth) {
        return todoService.getTodosByUser(auth.getName());
    }

    @PostMapping
    public TodoDto createTodo(Authentication auth, @RequestBody TodoCreateDto todoCreateDto) {
            return todoService.createTodo(auth.getName(), todoCreateDto);
    }

    @PutMapping("/{id}")
    public TodoDto updateTodo(Authentication auth,
                              @PathVariable String id,
                              @RequestBody TodoCreateDto dto) {
        // было: return todoService.updateTodo(auth.getName(), id, dto);
        return todoService.updateTodo(id, auth.getName(), dto);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(Authentication auth, @PathVariable String id) {
        // было: todoService.deleteTodo(auth.getName(), id);
        todoService.deleteTodo(id, auth.getName());
    }

    @PutMapping("/{id}/done")
    public TodoDto toggleDone(Authentication auth, @PathVariable String id) {
        // это ок, если сигнатура toggleDone(String id, String username)
        return todoService.toggleDone(id, auth.getName());
    }
}
