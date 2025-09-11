package com.kelcybertech.todo_list_api.service;

import com.kelcybertech.todo_list_api.model.TodoResponseModel;
import org.springframework.web.client.RestTemplate;

public class TodoListServices implements TodoListService {

    private final RestTemplate restTemplate;

    public TodoListServices(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;

    }

    @Override
    public TodoResponseModel userInfo(String id, String title, String description, String status, String created, String updated) {
        return null;
    }
}
