package com.crio.qcontest.commands;

import java.util.List;
import com.crio.qcontest.entities.Contestant; 
import com.crio.qcontest.services.ContestService;

public class AttendContestCommand implements ICommand {

    private final ContestService contestService;

    public AttendContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 3) {
            throw new IllegalArgumentException("Insufficient arguments provided to attend contest.");
        }
        
        try {
            // Extract contestId and userId from tokens
            Long contestId = Long.parseLong(tokens.get(1)); 
            Long userId = Long.parseLong(tokens.get(2));    

            // Invoke the attendContest method from ContestService
            Contestant contestant = contestService.attendContest(contestId, userId);

            // Print the Contestant details in the required format
            System.out.println(contestant.toString());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid contestId or userId provided.");
        }
    }
}
