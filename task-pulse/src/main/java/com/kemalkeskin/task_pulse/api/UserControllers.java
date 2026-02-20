package com.kemalkeskin.task_pulse.api;

import com.kemalkeskin.task_pulse.business.abstracts.UserService;
import com.kemalkeskin.task_pulse.business.dtoS.requests.UserRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.UserResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserControllers {

    @Autowired
    private UserService userService;

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> listUsers(){return userService.listUsers();}

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getById(@PathVariable int id){return userService.getById(id);}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addUser(@RequestBody  @Valid UserRequest userRequest){this.userService.addUser(userRequest);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteById(@PathVariable int id){this.userService.deleteById(id);}


}
