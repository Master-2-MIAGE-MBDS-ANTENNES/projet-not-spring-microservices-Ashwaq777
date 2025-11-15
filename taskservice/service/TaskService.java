package com.exam.taskservice.service;

import com.exam.taskservice.client.UserClient;
import com.exam.taskservice.entity.Task;
import com.exam.taskservice.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserClient userClient;

    public Task getTaskWithUsers(Long taskId) {
        Task task = taskRepository.findById(taskId).orElse(null);
        if (task != null && task.getUserIds() != null) {
            // Exemple: vérifier que les utilisateurs existent
            task.getUserIds().forEach(userId -> {
                Object user = userClient.getUserById(userId);
                System.out.println("User: " + user);
            });
        }
        return task;
    }
}