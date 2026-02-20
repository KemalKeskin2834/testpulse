package com.kemalkeskin.task_pulse.business.abstracts;

import com.kemalkeskin.task_pulse.business.dtoS.requests.TaskRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.TaskResponse;

import java.util.List;

public interface TaskService {

  List<TaskResponse>listTasks();

  TaskResponse getByIdTask(int id);

  void addTask(TaskRequest taskRequest);

  void deleteById(int id);
}
