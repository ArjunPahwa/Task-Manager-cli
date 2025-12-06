package com.task.taskmanager.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String description;
    
    @Column(nullable = false)
    private Boolean completed;

    public Task(String title, String description, Boolean completed){
        this.title = title;
        this.description = description;
        this.completed = completed;
    }
    
    public Task(String title, String description){
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public Task(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}

    public String getTitle(){return title;}
    public void setTitle(String title){this.title = title;}

    public String getDescription(){return description;}
    public void setDescription(String description){this.description = description;}

    public Boolean getCompleted(){return completed;}
    public void setCompleted(Boolean completed){this.completed = completed;}
}
