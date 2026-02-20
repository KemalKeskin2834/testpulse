package com.kemalkeskin.task_pulse.business.dtoS;

import com.kemalkeskin.task_pulse.business.dtoS.requests.TaskRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.TaskResponse;
import com.kemalkeskin.task_pulse.entities.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    /*
    şunu unutma eğer entity ve dto sınıfları arasında field isimleri farklıysa veya dönüş tipi farklıysa
    bunu manuel olarak metottun üstünde göstermeliyiz.

    örnek;
     @Mapping(source = "category", target = "categoryName")
     TaskResponse response(Task task);

     şunun gibi entity de category ama dto sınıfında ismim ve dönüş tipi değişiyor bizde bunu hemen methodun üstünde belirtiyoz
    */

    @Mapping(source = "user.firstName",target = "firstName")
    TaskResponse response(Task task);

    @Mapping(source = "userId",target = "user.id")
    Task task(TaskRequest taskRequest);

}
