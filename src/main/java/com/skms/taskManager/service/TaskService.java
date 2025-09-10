package com.skms.taskManager.service;

import com.skms.taskManager.model.Task;
import com.skms.taskManager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository repo;

    public List<Task> getAll() {
        return repo.findAll();
    }

    public Task create(Task task) {
        return repo.save(task);
    }

    public Task update(Long id, Task data) {
        Task existing = repo.findById(id).orElseThrow();
        existing.setTitle(data.getTitle());
        existing.setDescription(data.getDescription());
        existing.setStatus(data.getStatus());
        existing.setDueDate(data.getDueDate());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
