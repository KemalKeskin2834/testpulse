package com.kemalkeskin.task_pulse.business.concretes;

import com.kemalkeskin.task_pulse.business.abstracts.UserService;
import com.kemalkeskin.task_pulse.business.dtoS.UserMapper;
import com.kemalkeskin.task_pulse.business.dtoS.requests.UserRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.UserResponse;
import com.kemalkeskin.task_pulse.entities.User;
import com.kemalkeskin.task_pulse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserManager implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<UserResponse> listUsers() {
        return userRepository.findAll().stream().map(user -> userMapper.userResponse(user)).collect(Collectors.toList());
    }

    @Override
    public UserResponse getById(int id) {
        return userRepository.findById(id).map(user->userMapper.userResponse(user)).get();
    }

    @Override
    public void addUser(UserRequest userRequest) {
        User user=userMapper.userRequest(userRequest);
        this.userRepository.save(user);
    }

    @Override
    public void deleteById(int id) {
        this.userRepository.deleteById(id);
    }
}
