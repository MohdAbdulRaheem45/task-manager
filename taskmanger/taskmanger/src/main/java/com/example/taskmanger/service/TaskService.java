package com.example.taskmanger.service;

import com.example.taskmanger.entity.Tasks;
import com.example.taskmanger.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepo repo;

    public List<Tasks> getAlltasks() {
        return repo.findAll();
    }

    public String inserttask(Tasks task) {
        repo.save(task);
        return "Task Inserted";
    }

    public String update(int id, Tasks task) {
        repo.save(task);
        return  "Successfully Updated";
    }

    public String deletetask(int myid) {
        repo.deleteById(myid);
        return  "Task Deleted";
    }

    public Tasks getTask(int  id) {
        return  repo.findById(id).get();
    }
}
