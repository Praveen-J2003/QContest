package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contestant;
import com.crio.qcontest.services.ContestService;
import java.util.Comparator;

public class ContestHistoryCommand implements ICommand {

    private final ContestService contestService;

    public ContestHistoryCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 2) {
            throw new IllegalArgumentException("Insufficient arguments provided to view contest history.");
        }
        Long contestId = Long.parseLong(tokens.get(1)); // Convert String to Long
        List<Contestant> contestants = contestService.contestHistory(contestId);
        
        // Sort contestants by total score in descending order
        contestants.sort(Comparator.comparingInt(Contestant::getTotalScore).reversed());
    
        // Print the contestants' history with the required format
        int rank = contestants.size(); // Start rank from the total number of contestants
        for (Contestant contestant : contestants) {
            System.out.println(contestant.getUser().getName() + " : " + contestant.getTotalScore() + " [" + rank + "]");
            rank--; // Decrease rank as you go down the list
        }
    }
    
}
