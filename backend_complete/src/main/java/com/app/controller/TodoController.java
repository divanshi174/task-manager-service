package com.app.controller;

import com.app.model.Todo;
import com.app.service.TodoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

@RestController // <-- IMPORTANT
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService svc;

    public TodoController(TodoService svc) {
        this.svc = svc;
    }

    private String username() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping
    public List<Todo> list() {
        // ✅ Return the list itself (not size/flag)
        return svc.getAll(username());
    }

    @PostMapping
    public Todo create(@RequestBody Todo t) {
        return svc.create(username(), t);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo t) {
        return svc.update(username(), id, t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        svc.delete(username(), id);
    }
}