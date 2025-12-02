package com.crio.qcontest.services;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import java.util.Comparator;
import java.util.List;
import com.crio.qcontest.entities.User;
import com.crio.qcontest.repositories.IUserRepository;

public class UserService{

    private final IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Creates a new user with the specified name.
     * @param name Name of the user.
     * @return Created User object.
     */
    public User createUser(String name) {
        User newUser = new User(name);
        // Save the new user to the repository
        User user = userRepository.save(newUser);
        // Return the newly created User
        return user;

    }

    /**
     * Retrieves a list of users sorted by their score.
     * @param order Sorting order ("ASC" for ascending, "DESC" for descending).
     * @return List of users sorted by score as per the specified order.
     */
    public List<User> showLeaderBoard(String order) {
        List<User> users = userRepository.findAll();

        // Sort the users based on score
        if ("ASC".equalsIgnoreCase(order)) {
            // Sort in ascending order by score
            return users.stream()
                    .sorted((u1, u2) -> Integer.compare(u1.getScore(), u2.getScore()))
                    .collect(Collectors.toList());
        } else if ("DESC".equalsIgnoreCase(order)) {
            // Sort in descending order by score
            return users.stream()
                    .sorted((u1, u2) -> Integer.compare(u2.getScore(), u1.getScore()))
                    .collect(Collectors.toList());
        } else {
            // Return unsorted list if the order is not recognized
            return users;
        }

    } 
}