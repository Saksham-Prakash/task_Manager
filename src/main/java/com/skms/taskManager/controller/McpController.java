package com.skms.taskManager.controller;

import com.skms.taskManager.model.Task;
import com.skms.taskManager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/mcp")
@RequiredArgsConstructor
public class McpController {
    private final TaskService service;

    @PostMapping
    public Map<String, Object> handle(@RequestBody Map<String, Object> request) {
        String method = (String) request.get("method");
        Map<String, Object> params = (Map<String, Object>) request.get("params");
        String name = (String) params.get("name");
        Map<String, Object> arguments = (Map<String, Object>) params.get("arguments");

        Map<String, Object> response = new HashMap<>();
        response.put("id", request.get("id"));
        response.put("type", "result");

        switch (name) {
            case "listTasks" -> {
                response.put("result", service.getAll());
            }
            case "createTask" -> {
                Task task = new Task();
                task.setTitle((String) arguments.get("title"));
                task.setDescription((String) arguments.get("description"));
                task.setStatus(Task.Status.valueOf((String) arguments.get("status")));
                task.setDueDate(LocalDateTime.parse((String) arguments.get("dueDate")));
                response.put("result", service.create(task));
            }
            case "updateTask" -> {
                Long id = ((Number) arguments.get("id")).longValue();
                Task task = new Task();
                task.setTitle((String) arguments.get("title"));
                task.setDescription((String) arguments.get("description"));
                task.setStatus(Task.Status.valueOf((String) arguments.get("status")));
                task.setDueDate(LocalDateTime.parse((String) arguments.get("dueDate")));
                response.put("result", service.update(id, task));
            }
            case "deleteTask" -> {
                Long id = ((Number) arguments.get("id")).longValue();
                service.delete(id);
                response.put("result", "Deleted " + id);
            }
            default -> {
                response.put("error", "Unknown tool: " + name);
            }
        }
        return response;
    }
}
