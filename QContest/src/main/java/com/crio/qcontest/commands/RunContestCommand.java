package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.services.ContestService;

public class RunContestCommand implements ICommand {

    private final ContestService contestService;

    public RunContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 3) {
            System.out.println("Insufficient arguments.");
            return;
        }

        Long contestId = Long.valueOf(tokens.get(1));
        Long userId = Long.valueOf(tokens.get(2));

        try {
            contestService.runContest(contestId, userId);
            System.out.println("Contest run successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
}
