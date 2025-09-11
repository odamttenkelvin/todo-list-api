package com.kelcybertech.todo_list_api.service;

import com.kelcybertech.todo_list_api.model.TodoResponseModel;

public interface TodoListService {
   TodoResponseModel userInfo (String id, String title, String description,String status, String created,String updated);
}
