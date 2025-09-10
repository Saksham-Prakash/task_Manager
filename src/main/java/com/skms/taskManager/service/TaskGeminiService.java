package com.sksm.ai_workshop.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TaskGeminiService {

    private final Client client;

    // System prompt (role definition for Gemini)
    private static final String TASK_PROMPT = """
        You are an AI assistant for a Task Manager.
        The user can ask you about their tasks (stored in a database).
        
        - If the user wants to list tasks → respond with JSON: { "action": "listTasks" }
        - If the user wants to create a task → respond with JSON: { "action": "createTask", "title": "...", "description": "...", "dueDate": "..." }
        - If the user wants to update → respond with JSON: { "action": "updateTask", "id": 1, "status": "IN_PROGRESS" }
        - If the user wants to delete → respond with JSON: { "action": "deleteTask", "id": 1 }
        
        Always return only valid JSON.
        """;

    public TaskGeminiService(@Value("${GEMINI_API_KEY}") String apiKey) {
        this.client = Client.builder()
                .apiKey(apiKey)
                .build();
    }

    /**
     * Converts natural language into a structured action for MCP.
     */
    public String interpretUserRequest(String userPrompt) {
        String finalPrompt = TASK_PROMPT + "\n\nUser: " + userPrompt;

        log.debug("📤 Sending task request to Gemini: {}", finalPrompt);

        GenerateContentResponse response = client.models.generateContent(
                "gemini-2.0-flash",
                finalPrompt,
                null
        );

        String actionJson = response.text();

        log.info("🤖 Gemini interpreted action: {}", actionJson);

        return actionJson;
    }
}
