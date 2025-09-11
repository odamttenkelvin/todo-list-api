package com.kelcybertech.todo_list_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TodoResponseModel {
    private int statusCode;
    private String statusMessage;
    private String status;

}
