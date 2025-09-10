package com.skms.taskManager.repository;

import com.skms.taskManager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Query by status only
    List<Task> findByStatus(Task.Status status);

    // Query by due date only
    List<Task> findByDueDate(LocalDateTime dueDate);

    // Query by both
    List<Task> findByStatusAndDueDate(Task.Status status, LocalDateTime dueDate);
}
