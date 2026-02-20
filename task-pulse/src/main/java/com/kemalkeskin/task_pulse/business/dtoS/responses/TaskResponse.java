package com.kemalkeskin.task_pulse.business.dtoS.responses;

import java.time.LocalDate;

public class TaskResponse {

    private int id;

    private String taskHeader;

    private String description;

    private LocalDate taskDate;

    private LocalDate taskEndDate;

    private String firstName;

    public TaskResponse() {
    }

    public TaskResponse(int id, String taskHeader, String description, LocalDate taskDate, LocalDate taskEndDate,String firstName) {
        this.id = id;
        this.taskHeader = taskHeader;
        this.description = description;
        this.taskDate = taskDate;
        this.taskEndDate = taskEndDate;
        this.firstName=firstName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}
