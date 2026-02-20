package com.kemalkeskin.task_pulse.business.dtoS;

import com.kemalkeskin.task_pulse.business.dtoS.requests.TaskRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.TaskResponse;
import com.kemalkeskin.task_pulse.entities.Task;
import com.kemalkeskin.task_pulse.entities.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-27T20:24:58+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public TaskResponse response(Task task) {
        if ( task == null ) {
            return null;
        }

        TaskResponse taskResponse = new TaskResponse();

        taskResponse.setFirstName( taskUserFirstName( task ) );
        taskResponse.setId( task.getId() );
        taskResponse.setTaskHeader( task.getTaskHeader() );
        taskResponse.setDescription( task.getDescription() );
        taskResponse.setTaskDate( task.getTaskDate() );
        taskResponse.setTaskEndDate( task.getTaskEndDate() );

        return taskResponse;
    }

    @Override
    public Task task(TaskRequest taskRequest) {
        if ( taskRequest == null ) {
            return null;
        }

        Task task = new Task();

        task.setUser( taskRequestToUser( taskRequest ) );
        task.setTaskHeader( taskRequest.getTaskHeader() );
        task.setDescription( taskRequest.getDescription() );
        task.setTaskDate( taskRequest.getTaskDate() );
        task.setTaskEndDate( taskRequest.getTaskEndDate() );

        return task;
    }

    private String taskUserFirstName(Task task) {
        User user = task.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getFirstName();
    }

    protected User taskRequestToUser(TaskRequest taskRequest) {
        if ( taskRequest == null ) {
            return null;
        }

        User user = new User();

        user.setId( taskRequest.getUserId() );

        return user;
    }
}
