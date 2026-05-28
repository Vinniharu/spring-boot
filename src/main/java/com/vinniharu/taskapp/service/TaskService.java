package com.vinniharu.taskapp.service;

import com.vinniharu.taskapp.dto.TaskRequest;
import com.vinniharu.taskapp.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    List<TaskResponse> getAllTasks();

    TaskResponse getTaskById(Long id);

    TaskResponse updateTask(Long id, TaskRequest request);

    TaskResponse completeTask(Long id);

    void deleteTask(Long id);
}
