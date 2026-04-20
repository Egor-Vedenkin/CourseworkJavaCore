package org.skypro.exam.service.impl;

import org.skypro.exam.model.Question;
import org.skypro.exam.service.QuestionService;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public void add(String question, String answer) {
        add(new Question(question, answer));
    }

    @Override
    public void add(Question question) {
        questions.add(question);
    }

    @Override
    public void remove(Question question) {
        questions.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableCollection(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            return null; // Или можно бросить исключение, если требуется по ТЗ
        }
        int index = random.nextInt(questions.size());
        return new ArrayList<>(questions).get(index);
    }
}