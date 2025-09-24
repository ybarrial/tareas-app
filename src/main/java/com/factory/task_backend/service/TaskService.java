package com.factory.task_backend.service;


import com.factory.task_backend.entity.Task;
import com.factory.task_backend.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> listar() {
        return repo.findAll();
    }

    public Task crear(Task task) {
        task.setCompletada(false);
        return repo.save(task);
    }

    public Optional<Task> marcarCompletada(Long id) {
        Optional<Task> opt = repo.findById(id);
        opt.ifPresent(task -> {
            task.setCompletada(true);
            repo.save(task);
        });
        return opt;
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
