package org.skypro.exam.service.impl;

import org.skypro.exam.exception.NotEnoughQuestionsException;
import org.skypro.exam.model.Question;
import org.skypro.exam.service.ExaminerService;
import org.skypro.exam.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    @Autowired
    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            return Collections.emptyList();
        }
        Set<Question> result = new HashSet<>();
        int available = questionService.getAll().size();
        if (amount > available) {
            throw new NotEnoughQuestionsException("Недостаточно вопросов. Доступно: " + available + ", запрошено: " + amount);
        }
        while (result.size() < amount) {
            Question q = questionService.getRandomQuestion();
            if (q != null) {
                result.add(q);
            }
        }
        return result;
    }
}