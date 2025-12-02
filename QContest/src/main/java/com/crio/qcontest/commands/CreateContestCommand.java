package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contest;
import com.crio.qcontest.entities.DifficultyLevel;
import com.crio.qcontest.services.ContestService;

public class CreateContestCommand implements ICommand {

    private final ContestService contestService; 

    public CreateContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 5) {
            throw new IllegalArgumentException("Insufficient arguments provided to create a contest.");
        }
    
        String name = tokens.get(1);
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(2).toUpperCase()); // Parse difficulty level
        Long userId = Long.parseLong(tokens.get(3)); // Convert user ID to Long
        Integer numOfQuestions = Integer.parseInt(tokens.get(4)); // Convert number of questions to Integer
    
        // Call the service to create the contest
        Contest contest = contestService.createContest(name, level, userId, numOfQuestions);
    
        // Print the contest ID in the required format without extra brackets
        System.out.println("Contest Id: " + contest.getId());
    }
    
    
}
