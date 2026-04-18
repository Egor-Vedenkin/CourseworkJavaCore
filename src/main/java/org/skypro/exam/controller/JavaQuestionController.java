package org.skypro.exam.controller;

import org.skypro.exam.model.Question;
import org.skypro.exam.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {
    private final QuestionService questionService;

    @Autowired
    public JavaQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/add")
    public String addQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        questionService.add(question, answer);
        return "Вопрос добавлен";
    }

    @DeleteMapping("/remove")
    public String removeQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        questionService.remove(new Question(question, answer));
        return "Вопрос удалён";
    }

    @GetMapping("")
    public Collection<Question> getAllQuestions() {
        return questionService.getAll();
    }
}