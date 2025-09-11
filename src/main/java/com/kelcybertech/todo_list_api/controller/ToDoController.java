package com.kelcybertech.todo_list_api.controller;

import com.kelcybertech.todo_list_api.model.TodoModel;
import com.kelcybertech.todo_list_api.model.TodoResponseModel;
import com.kelcybertech.todo_list_api.service.TodoListService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todoInfo")
public class ToDoController {

    private final TodoListService todoListServices;

    public ToDoController(TodoListService todoListServices) {
        this.todoListServices = todoListServices;
    }


    @PostMapping (value = {"/todo-list"}, produces = "application/json", consumes = "application/json")
    public ResponseEntity <TodoResponseModel> todoList(@RequestBody TodoModel todoModel){

        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;

        TodoResponseModel todoResponseModel = new TodoResponseModel(400, "Details must not be blank", "Error");

        if(todoModel != null){
            String id = todoModel.getId();
            String title = todoModel.getTitle();
            String description = todoModel.getDescription();
            String status = todoModel.getStatus();
            String created = todoModel.getCreated();
            String updated = todoModel.getUpdated();

            if (id == null || id.isEmpty() || title == null || title.isEmpty() || description == null || description.isEmpty() || status == null || status.isEmpty()
            || created == null || created.isEmpty() || updated == null || updated.isEmpty() || updated.isEmpty()) {
                httpStatus = HttpStatus.BAD_REQUEST;
            } else
            {
                todoResponseModel = todoListServices.userInfo(id,title,description,status,created,updated);

                int statusCode = todoResponseModel.getStatusCode();
                httpStatus = HttpStatus.valueOf(statusCode);

                if (statusCode == 200) {
                    System.out.println("Todo successful created");
                } else if (statusCode == 404) {
                    System.out.println("Invalid parameters");
                }
            }

        }


        return ResponseEntity.status(httpStatus).body(todoResponseModel);
    }
}
