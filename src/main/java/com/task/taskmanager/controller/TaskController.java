package com.task.taskmanager.controller;

import org.springframework.web.bind.annotation.RestController;

import com.task.taskmanager.model.Task;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import java.util.List;
import java.util.Map;

import com.task.taskmanager.service.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;




@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    @GetMapping("/test")
    public String test() {
        return "Hello world!";
    }
    

    
    @GetMapping("/alltasks")
    public List<Task> getallTasks() {
        return taskService.getallTasks();
    }

    @GetMapping("/uncompleted")
    public List<Task> getUncompletedTasks() {
        return taskService.findbyCompletedFalse();
    }
    

    @PostMapping
    public Task createTask(@RequestBody Task Task) {
        
        return taskService.createTask(Task);

    }


    //Use Map<> to ensure proper JSON binding
    @PatchMapping("/{id}")
    public void updateTask(@PathVariable Long id, @RequestBody Map<String,Object> updates){

        taskService.updateTask(id, (String) updates.get("description"), (Boolean) updates.get("completed"));

    }
    

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){

        taskService.deleteTask(id);

    }    



}
