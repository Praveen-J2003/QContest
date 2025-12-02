package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.services.ContestService;

public class WithdrawContestCommand implements ICommand {

    private final ContestService contestService;

    public WithdrawContestCommand(ContestService contestService) {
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
            boolean success = contestService.withdrawContest(contestId, userId);
            if (success) {
                System.out.println("User with an id " + userId + "withdrawn from contest with an id " + contestId);
            } else {
                System.out.println("Could not withdraw from the contest.");
            }
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
