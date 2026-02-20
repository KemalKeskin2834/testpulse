package com.kemalkeskin.task_pulse.business.dtoS;

import com.kemalkeskin.task_pulse.business.dtoS.requests.UserRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.UserResponse;
import com.kemalkeskin.task_pulse.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserResponse userResponse(User user);

    User userRequest(UserRequest userRequest);
}
