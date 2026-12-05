package com.taskflow.taskflowapi.dto;

import com.taskflow.taskflowapi.entity.TaskPriority;
import com.taskflow.taskflowapi.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {

    @NotBlank
    @Size(max = 150)
    private String title;

    @Size(max = 300)
    private String description;

    @NotNull
    private TaskStatus status;

    @NotNull
    private TaskPriority priority;
}
