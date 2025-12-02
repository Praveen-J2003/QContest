package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.DifficultyLevel;
import com.crio.qcontest.entities.Question;
import com.crio.qcontest.services.QuestionService;

public class ListQuestionsCommand implements ICommand{

    private final QuestionService questionService;

    public ListQuestionsCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void invoke(List<String> tokens) {
        String level = tokens.get(1);
        List<Question> questionList = questionService.listQuestions(DifficultyLevel.valueOf(level));

        // Print the questions in the expected format
        questionList.forEach(question -> 
            System.out.println("[Question [id=" + question.getId() + "]]")
        );
    }
    
}
