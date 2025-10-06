package cohort_65.java.todospringsecurity.todo.service;

import cohort_65.java.todospringsecurity.todo.dao.TodoRepository;
import cohort_65.java.todospringsecurity.todo.dto.TodoCreateDto;
import cohort_65.java.todospringsecurity.todo.dto.TodoDto;
import cohort_65.java.todospringsecurity.todo.dto.exception.TodoTaskNotFoundException;
import cohort_65.java.todospringsecurity.todo.model.Todo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;
    private final ModelMapper modelMapper;

    @Override
    public TodoDto createTodo(String username, TodoCreateDto dto) {
        Todo todo = modelMapper.map(dto, Todo.class);
        todo.setUsername(username);
        todo.setDone(false);
        return modelMapper.map(todoRepository.save(todo), TodoDto.class);
    }

    @Override
    public TodoDto updateTodo(String id, String username, TodoCreateDto dto) {
        Todo todo = todoRepository.findById(id).orElseThrow(TodoTaskNotFoundException::new);
        if (!todo.getUsername().equals(username))
            throw new AccessDeniedException("You can update only your own tasks");
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        return  modelMapper.map(todoRepository.save(todo), TodoDto.class);
    }

    @Override
    public void deleteTodo(String id, String username) {
        Todo todo = todoRepository.findById(id).orElseThrow(TodoTaskNotFoundException::new);
        if (!todo.getUsername().equals(username))
            throw new AccessDeniedException("You can delete only your own tasks");
        todoRepository.deleteById(id);


    }

    @Override
    public List<TodoDto> getTodosByUser(String username) {
        return todoRepository.findByUsername(username)
                .stream()
                .map(todo -> modelMapper.map(todo, TodoDto.class))
                .toList();
    }

    @Override
    public TodoDto toggleDone(String id, String username) {
        Todo todo = todoRepository.findById(id).orElseThrow(TodoTaskNotFoundException::new);
        if (!todo.getUsername().equals(username))
            throw new AccessDeniedException("You can delete only your own tasks");
        todo.setDone(!todo.isDone());
        return modelMapper.map(todoRepository.save(todo),TodoDto.class);
    }
}
