package org.example.questionservice.service;

import lombok.RequiredArgsConstructor;
import org.example.questionservice.dto.AnswerResponse;
import org.example.questionservice.dto.QuestionDto;
import org.example.questionservice.model.question;
import org.example.questionservice.repository.QuestionRepository;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    @Transactional(readOnly = true)
    public List<question> getQuestions() {
        return questionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<question> getQuestionsByCategory(String category) {
        return questionRepository.findAllByCategory(category.toUpperCase()).orElse(new ArrayList<>());
    }

    @Transactional
    public void addQuestion(question question) {
        question.setCategory(question.getCategory().toUpperCase());
        questionRepository.save(question);
    }

    @Transactional(readOnly = true)
    public List<Integer> generateQuestionsIdsForQuiz(String category) {
        List<question> questions = questionRepository.getRandomQuestionsIdByCategory(category.toUpperCase(), 5).orElse(new ArrayList<>());
        return questions.stream().map(question::getId).toList();
    }

    @Transactional(readOnly = true)
    public List<QuestionDto> getQuestionsFromId(List<Integer> questionIds) {
        List<question> questions = questionRepository.findAllById(questionIds);
        return questions.stream().map(this::toQuestionDto).toList();
    }

    private QuestionDto toQuestionDto(question question) {
        return new QuestionDto(question.getId(),
                question.getQuestionTitle(),
                question.getOption1(),
                question.getOption2(),
                question.getOption3(),
                question.getOption4());
    }

    @Transactional(readOnly = true)
    public int getScore(List<AnswerResponse> answers) {
        int Points = 0;

        for (AnswerResponse answer : answers) {
            question question = questionRepository.findById(answer.id()).get();
            boolean correct = answer.Answer().equalsIgnoreCase(question.getRightAnswer());
            if (correct) {
                Points++;
            }
        }

        return Points;
    }
}
