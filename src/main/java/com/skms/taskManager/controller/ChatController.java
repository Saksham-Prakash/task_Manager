//package com.skms.taskManager.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import com.skms.taskManager.dto.TaskAction;
//import com.skms.taskManager.service.TaskService;
//import  com.sksm.ai_workshop.service.TaskGeminiService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/chat")
//@RequiredArgsConstructor
//public class ChatController {
//
//    private final TaskGeminiService geminiService;
//    private final TaskService taskService; // your DB/MCP operations
//    private final ObjectMapper objectMapper = new ObjectMapper();
//
//    @PostMapping
//    public Object handleUserRequest(@RequestBody String userPrompt) {
//        try {
//            // Step 1: Ask Gemini to interpret the prompt
//            String actionJson = geminiService.interpretUserRequest(userPrompt);
//
//            // Step 2: Parse JSON into TaskAction
//            TaskAction action = objectMapper.readValue(actionJson, TaskAction.class);
//
//            // Step 3: Dispatch to MCP (DB layer)
//            return switch (action.getAction()) {
//                case "listTasks" -> taskService.listTasks(action.getStatus(), action.getDueDate());
//                case "createTask" -> taskService.createTask(
//                        action.getTitle(),
//                        action.getDescription(),
//                        action.getDueDate()
//                );
//                case "updateTask" -> taskService.updateTask(
//                        action.getId(),
//                        action.getStatus()
//                );
//                case "deleteTask" -> taskService.deleteTask(action.getId());
//                default -> "Unknown action: " + action.getAction();
//            };
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "❌ Error processing request: " + e.getMessage();
//        }
//    }
//}
