package cohort_65.java.todospringsecurity.todo.dao;

import cohort_65.java.todospringsecurity.todo.model.Todo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TodoRepository  extends MongoRepository<Todo,String> {
    List<Todo> findByUsername(String username);
}
