package com.task.taskmanager.service;

import org.springframework.stereotype.Service;

import com.task.taskmanager.repository.TaskRepository;

import com.task.taskmanager.model.Task;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository=taskRepository;
    }

    public List<Task> getallTasks(){
        return taskRepository.findAll();
    }

    public Task createTask(Task Task){
        return taskRepository.save(Task);
    }

    public void deleteTask(Long Id){
        
        Optional<Task> optionalTask=taskRepository.findById(Id);

        if (optionalTask.isPresent()){
            taskRepository.deleteById(Id);
        }else{
            throw new RuntimeException("Task Not Found");
        }

    }

    public void updateTask(Long Id, String Description, Boolean completed){
        
        Task updtask=taskRepository.findById(Id)
            .orElseThrow(()-> new RuntimeException("Task not found"));

        if (Description!=null){updtask.setDescription(Description);}
        if (completed!=null){updtask.setCompleted(completed);}

        taskRepository.save(updtask);

    }

    public List<Task> findbyCompletedFalse(){
        return taskRepository.findByCompletedFalse();
    }

}
