package com.example.taskmanger.controller;


import com.example.taskmanger.entity.Tasks;
import com.example.taskmanger.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.ResourceUrlProvider;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {
    @Autowired
    private TaskService service;
    @Autowired
    private ResourceUrlProvider resourceUrlProvider;

    @GetMapping
    public List<Tasks> getAllTasks() {
        return service.getAlltasks();
    }

    @PostMapping
    public String insertTask(@RequestBody Tasks task) {
        return service.inserttask(task);
    }
    @GetMapping("/{id}")
    public Tasks getTask(@PathVariable int id){
        return service.getTask(id);
    }

    @PutMapping("/{id}")
    public String updateTask(@PathVariable int id, @RequestBody Tasks task) {
        return service.update(id, task);
    }

    @DeleteMapping("/{myid}")
    public String deleteTask(@PathVariable int myid) {
        return  service.deletetask(myid);
    }
}
