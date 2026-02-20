package com.kemalkeskin.task_pulse.business.concretes;

import com.kemalkeskin.task_pulse.business.abstracts.TaskService;
import com.kemalkeskin.task_pulse.business.dtoS.TaskMapper;
import com.kemalkeskin.task_pulse.business.dtoS.requests.TaskRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.TaskResponse;
import com.kemalkeskin.task_pulse.entities.Task;
import com.kemalkeskin.task_pulse.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskManager implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskMapper taskMapper;


    @Override
    public List<TaskResponse> listTasks() {
        return taskRepository.findAll().stream().map(taskMapper::response).collect(Collectors.toList());
    }

    @Override
    public TaskResponse getByIdTask(int id) {
        return  taskRepository.findById(id).map(task -> taskMapper.response(task)).get();
    }

    @Override
    public void addTask(TaskRequest taskRequest) {

        Task task=taskMapper.task(taskRequest);
        this.taskRepository.save(task);
    }

    @Override
    public void deleteById(int id) {
        this.taskRepository.deleteById(id);
    }
}
