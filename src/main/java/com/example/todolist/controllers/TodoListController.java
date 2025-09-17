package com.example.todolist.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TodoListController {

    @GetMapping("/")
    public String getAllTodos(){
        return "Hello Todos";
    }
}
