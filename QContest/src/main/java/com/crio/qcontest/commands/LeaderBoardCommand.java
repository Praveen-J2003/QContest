package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.User;
import com.crio.qcontest.services.UserService;

public class LeaderBoardCommand implements ICommand {

    private final UserService userService;

    public LeaderBoardCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void invoke(List<String> tokens) {
        String order = tokens.size() > 1 ? tokens.get(1) : "DESC";  // Default to "DESC"

        // Retrieve the leaderboard from the service
        List<User> leaderboard = userService.showLeaderBoard(order);

        // Print the leaderboard details
        leaderboard.forEach(user -> 
            System.out.println(user.getName() + " : " + user.getScore())
        );
    }  
}
