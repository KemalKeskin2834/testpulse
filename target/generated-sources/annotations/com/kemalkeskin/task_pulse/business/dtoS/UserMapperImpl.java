package com.kemalkeskin.task_pulse.business.dtoS;

import com.kemalkeskin.task_pulse.business.dtoS.requests.UserRequest;
import com.kemalkeskin.task_pulse.business.dtoS.responses.UserResponse;
import com.kemalkeskin.task_pulse.entities.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-27T20:24:59+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserResponse userResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse userResponse = new UserResponse();

        userResponse.setId( user.getId() );
        userResponse.setFirstName( user.getFirstName() );
        userResponse.setLastName( user.getLastName() );

        return userResponse;
    }

    @Override
    public User userRequest(UserRequest userRequest) {
        if ( userRequest == null ) {
            return null;
        }

        User user = new User();

        user.setFirstName( userRequest.getFirstName() );
        user.setLastName( userRequest.getLastName() );
        user.setEmail( userRequest.getEmail() );

        return user;
    }
}
