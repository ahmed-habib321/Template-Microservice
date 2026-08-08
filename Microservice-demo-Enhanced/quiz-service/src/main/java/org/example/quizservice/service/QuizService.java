package org.example.quizservice.service;

import lombok.RequiredArgsConstructor;
import org.example.quizservice.dto.AnswerResponse;
import org.example.quizservice.dto.QuestionDto;
import org.example.quizservice.client.questionClient;
import org.example.quizservice.exception.QuizNotFoundException;
import org.example.quizservice.model.Quiz;
import org.example.quizservice.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {
    private final QuizRepository quizRepository;
    private final questionClient questionClient;

    @Transactional
    public void createQuiz(String category, String title) {
        List<Integer> questions = questionClient.generateQuestionsIdsForQuiz(category);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepository.save(quiz);
    }

    @Transactional(readOnly = true)
    public List<QuestionDto> getQuizQuestions(String title) {
        Quiz quiz = quizRepository.findById(title).orElseThrow(QuizNotFoundException::new);
        List<Integer> questions = quiz.getQuestionIds();
        return questionClient.getQuestionsForQuiz(questions);
    }

    @Transactional(readOnly = true)
    public Integer getResult(List<AnswerResponse> responses) {
        return questionClient.getScore(responses);
    }

}
