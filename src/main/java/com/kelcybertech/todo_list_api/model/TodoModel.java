package com.kelcybertech.todo_list_api.model;

import lombok.Data;

@Data
public class TodoModel {
    private String id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String created;
    private String updated;
}
