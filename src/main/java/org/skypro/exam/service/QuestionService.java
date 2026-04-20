package org.skypro.exam.service;

import org.skypro.exam.model.Question;
import java.util.Collection;

public interface QuestionService {
    void add(String question, String answer);
    void add(Question question);
    void remove(Question question);
    Collection<Question> getAll();
    Question getRandomQuestion();
}