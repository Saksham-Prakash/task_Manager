package com.skms.taskManager.dto;

import lombok.Data;

@Data
public class TaskAction {
    private String action;     // listTasks, createTask, updateTask, deleteTask
    private Long id;           // for update/delete
    private String title;      // for create
    private String description;// for create
    private String status;     // for update
    private String dueDate;    // for create/list filtering
}
