package org.skypro.exam.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.exam.model.Question;
import java.util.Collection;
import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private JavaQuestionService questionService = new JavaQuestionService();

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
    }

    @Test
    void addQuestion_AddsUniqueQuestion() {
        questionService.add("Q1", "A1");
        assertEquals(1, questionService.getAll().size());
    }

    @Test
    void addQuestion_DuplicateNotAdded() {
        questionService.add("Q1", "A1");
        questionService.add("Q1", "A1");
        assertEquals(1, questionService.getAll().size());
    }

    @Test
    void removeQuestion_RemovesExisting() {
        Question q = new Question("Q1", "A1");
        questionService.add(q);
        questionService.remove(q);
        assertTrue(questionService.getAll().isEmpty());
    }
}