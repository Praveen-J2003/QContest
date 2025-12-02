package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.User;
import com.crio.qcontest.services.UserService;

public class CreateUserCommand implements ICommand{

    private final UserService userService;

    public CreateUserCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 2) {
            throw new IllegalArgumentException("Insufficient arguments provided to create a user.");
        }
    
        String userName = tokens.get(1);
    
        // Call the service to create the user
        User user = userService.createUser(userName);
    
        // Output the created user's ID in the required format
        System.out.println("User Id: " + user.getId());
    }
    
}

