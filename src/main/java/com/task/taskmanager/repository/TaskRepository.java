package com.task.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.task.taskmanager.model.Task;
import java.util.List;


@Repository
public interface TaskRepository extends JpaRepository<Task,Long>{


    List<Task> findByCompletedFalse();
}
