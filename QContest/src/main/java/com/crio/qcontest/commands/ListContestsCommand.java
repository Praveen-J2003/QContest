package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contest;
import com.crio.qcontest.entities.DifficultyLevel;
import com.crio.qcontest.services.ContestService;

public class ListContestsCommand implements ICommand {

    private final ContestService contestService;

    public ListContestsCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        DifficultyLevel level = tokens.size() > 1 ? DifficultyLevel.valueOf(tokens.get(1).toUpperCase()) : null;
        List<Contest> contests = contestService.listContests(level);

        // Print the contest details in the correct format
        contests.forEach(contest -> 
            System.out.println("[Contest [id=" + contest.getId() + "]]")
        );
    }
    
}
