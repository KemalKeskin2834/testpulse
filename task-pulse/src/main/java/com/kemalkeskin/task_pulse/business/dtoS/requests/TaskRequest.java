package com.kemalkeskin.task_pulse.business.dtoS.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class TaskRequest {

    @NotBlank(message = "cannot be left blank")
    @NotNull(message = "cannot be left null")
    private String taskHeader;

    @NotBlank(message = "cannot be left blank")
    @NotNull(message = "cannot be left null")
    private String description;

    @NotNull(message = "cannot be left null")
    private LocalDate taskDate;

    @NotNull(message = "cannot be left null")
    private LocalDate taskEndDate;

    @NotNull(message = "cannot be left null")
    private int userId;

    public TaskRequest() {
    }

    public TaskRequest(String taskHeader, String description, LocalDate taskDate, LocalDate taskEndDate,int userId) {
        this.taskHeader = taskHeader;
        this.description = description;
        this.taskDate = taskDate;
        this.taskEndDate = taskEndDate;
        this.userId=userId;
    }

    public String getTaskHeader() {
        return taskHeader;
    }

    public void setTaskHeader(String taskHeader) {
        this.taskHeader = taskHeader;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getTaskDate() {
        return taskDate;
    }

    public void setTaskDate(LocalDate taskDate) {
        this.taskDate = taskDate;
    }

    public LocalDate getTaskEndDate() {
        return taskEndDate;
    }

    public void setTaskEndDate(LocalDate taskEndDate) {
        this.taskEndDate = taskEndDate;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
