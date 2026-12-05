package com.taskflow.taskflowapi.service;

import com.taskflow.taskflowapi.dto.TaskRequest;
import com.taskflow.taskflowapi.dto.TaskResponse;
import com.taskflow.taskflowapi.entity.Task;
import com.taskflow.taskflowapi.entity.TaskPriority;
import com.taskflow.taskflowapi.entity.TaskStatus;
import com.taskflow.taskflowapi.repository.TaskRepository;
import com.taskflow.taskflowapi.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void testAddition(){
        int result = 5+3 ;
        assertEquals(8, result);
        assertNotNull("Task");
        assertTrue(result > 0);

    }

    @Test
    void testCreateTask(){
        TaskRequest taskRequest = new TaskRequest();
        taskRequest.setTitle("Learn JUnit");
        taskRequest.setDescription("Practice Mockito");
        taskRequest.setStatus(TaskStatus.IN_PROGRESS);
        taskRequest.setPriority(TaskPriority.HIGH);

        Task savedTask = new Task();
        savedTask.setId(1L);
        savedTask.setTitle("Learn JUnit");
        savedTask.setDescription("Practice Mockito");
        savedTask.setStatus(TaskStatus.IN_PROGRESS);
        savedTask.setPriority(TaskPriority.HIGH);

        when(taskRepository.save(any(Task.class)))
                .thenReturn(savedTask);

        TaskResponse taskResponse = taskService.createTask(taskRequest);
        assertEquals("Learn JUnit", taskResponse.getTitle());

        verify(taskRepository).save(any(Task.class));

        verify(taskRepository,
                times(1)).save(any(Task.class));
    }
}
