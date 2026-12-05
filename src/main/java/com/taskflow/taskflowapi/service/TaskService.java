package com.taskflow.taskflowapi.service;

import com.taskflow.taskflowapi.dto.TaskRequest;
import com.taskflow.taskflowapi.dto.TaskResponse;
import com.taskflow.taskflowapi.entity.Task;
import com.taskflow.taskflowapi.exception.ResourceNotFoundException;
import com.taskflow.taskflowapi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskResponse createTask(TaskRequest taskRequest){
        Task task = new Task();
        BeanUtils.copyProperties(taskRequest,task);
        task = taskRepository.save(task);
        TaskResponse taskResponse = new TaskResponse();
        BeanUtils.copyProperties(task,taskResponse);
        return taskResponse;
    }

    public List<TaskResponse> getAllTasks(){
        List<Task> allTasks = taskRepository.findAll();
        List<TaskResponse> allTaskResponses = new ArrayList<>();
        for(Task task : allTasks){
            TaskResponse taskResponse = new TaskResponse();
            BeanUtils.copyProperties(task,taskResponse);
            allTaskResponses.add(taskResponse);
        }
        return allTaskResponses;
    }

    public TaskResponse getTaskById(Long id){
        Task foundTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task is not found: " + id));
        TaskResponse taskResponse = new TaskResponse();
        BeanUtils.copyProperties(foundTask,taskResponse);
        return taskResponse;
    }

    public TaskResponse updateTask(Long id , TaskRequest taskRequest){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task is not found: " + id));
        BeanUtils.copyProperties(taskRequest,task);
        task = taskRepository.save(task);
        TaskResponse taskResponse = new TaskResponse();
        BeanUtils.copyProperties(task , taskResponse);
        return taskResponse;
    }

    public void deleteTask(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task is not found: " + id));
        taskRepository.delete(task);
    }
}


