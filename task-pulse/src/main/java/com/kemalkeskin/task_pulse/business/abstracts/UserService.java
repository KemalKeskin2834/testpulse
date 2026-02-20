package com.kemalkeskin.task_pulse.business.abstracts;

import com.kemalkeskin.task_pulse.business.dtoS.requests.UserRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.UserResponse;

import java.util.List;

public interface UserService {

    List<UserResponse>listUsers();

    UserResponse getById(int id);

    void addUser(UserRequest userRequest);

    void deleteById(int id);

}
