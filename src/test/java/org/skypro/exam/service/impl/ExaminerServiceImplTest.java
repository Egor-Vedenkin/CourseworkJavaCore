package org.skypro.exam.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.exam.exception.NotEnoughQuestionsException;
import org.skypro.exam.model.Question;
import org.skypro.exam.service.QuestionService;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ExaminerServiceImplTest {
    @Mock
    private QuestionService questionService;
    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getQuestions_WhenAmountIsZero_ReturnsEmptyList() {
        assertTrue(examinerService.getQuestions(0).isEmpty());
    }

    @Test
    void getQuestions_WhenNotEnoughQuestions_ThrowsException() {
        when(questionService.getAll()).thenReturn(Collections.emptyList());
        assertThrows(NotEnoughQuestionsException.class, () -> examinerService.getQuestions(1));
    }

    @Test
    void getQuestions_WhenEnoughQuestions_ReturnsUniqueSet() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        when(questionService.getAll()).thenReturn(Arrays.asList(q1, q2));
        when(questionService.getRandomQuestion()).thenReturn(q1, q2);
        Collection<Question> result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
    }
}