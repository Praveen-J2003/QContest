package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.DifficultyLevel;
import com.crio.qcontest.entities.Question;
import com.crio.qcontest.services.QuestionService;

public class CreateQuestionCommand implements ICommand{
    private final QuestionService questionService;

    public CreateQuestionCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 4) {
            throw new IllegalArgumentException("Insufficient arguments provided to create a question.");
        }
    
        String questionText = tokens.get(1);
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(2).toUpperCase());
        Integer score = Integer.parseInt(tokens.get(3));
    
        // Call the service to create the question
        Question question = questionService.createQuestion(questionText, level, score);
    
        // Check for ID or fallback and print in the required format
        if (question.getId() != null) {
            System.out.println("Question Id: " + question.getId());
        } else {
            System.out.println("Question Created: " + question.toString());
        }
    }

}
