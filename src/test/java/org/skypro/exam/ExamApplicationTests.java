package org.skypro.exam;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.exam.controller.ExamController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.skypro.exam.model.Question;
import org.skypro.exam.service.ExaminerService;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExamController.class)
@Import(ExamController.class) // Явно импортируем контроллер, если нужно
public class ExamApplicationTests {
    @Autowired
    private MockMvc mockMvc;
    @Mock // Используем стандартный @Mock из Mockito
    private ExaminerService examinerService;
    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getQuestions_ReturnsQuestions() throws Exception {
        Question q = new Question("Q1", "A1");
        when(examinerService.getQuestions(1)).thenReturn(List.of(q));
        mockMvc.perform(get("/exam/get/1"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(List.of(q))));
    }
}
