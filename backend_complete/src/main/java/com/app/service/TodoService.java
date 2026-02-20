package com.app.service;

import com.app.model.Todo;
import com.app.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    public List<Todo> getAll(String owner) {
        // ✅ Return a List<Todo>
        return repo.findByOwner(owner);
    }

    public Todo create(String owner, Todo t) {
        t.setId(null);
        t.setOwner(owner);
        return repo.save(t);
    }

    public Todo update(String owner, Long id, Todo t) {
        Todo current = repo.findById(id).orElseThrow();
        if (!owner.equals(current.getOwner())) {
            throw new RuntimeException("Forbidden"); // replace with proper AccessDeniedException if you like
        }
        current.setTitle(t.getTitle());
        current.setCompleted(t.isCompleted());
        return repo.save(current);
    }

    public void delete(String owner, Long id) {
        Todo current = repo.findById(id).orElseThrow();
        if (!owner.equals(current.getOwner())) {
            throw new RuntimeException("Forbidden");
        }
        repo.delete(current);
    }
}