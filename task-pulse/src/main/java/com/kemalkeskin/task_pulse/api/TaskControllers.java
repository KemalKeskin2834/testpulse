package com.kemalkeskin.task_pulse.api;

import com.kemalkeskin.task_pulse.business.abstracts.TaskService;
import com.kemalkeskin.task_pulse.business.dtoS.requests.TaskRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.TaskResponse;
import com.kemalkeskin.task_pulse.entities.Task;
import com.kemalkeskin.task_pulse.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskControllers {

    @Autowired
    private TaskService taskService;


    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<TaskResponse>listTasks(){
        return taskService.listTasks();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse getById(@PathVariable int id){return taskService.getByIdTask(id);}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addTask(@RequestBody @Valid TaskRequest taskRequest) {this.taskService.addTask(taskRequest);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteById(@PathVariable int id){this.taskService.deleteById(id);}
}
