package org.example.questionservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.questionservice.dto.AnswerResponse;
import org.example.questionservice.dto.QuestionDto;
import org.example.questionservice.model.question;
import org.example.questionservice.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/question")
@RequiredArgsConstructor
public class questionController {

    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<question>> getQuestions() {
        return ResponseEntity.ok(questionService.getQuestions());
    }

    @GetMapping("{Category}")
    public ResponseEntity<List<question>> getQuestionsByCategory(@PathVariable String Category) {
        return ResponseEntity.ok(questionService.getQuestionsByCategory(Category));
    }

    @PostMapping
    public ResponseEntity<Void> add(@RequestBody question question) {
        questionService.addQuestion(question);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("generateQuiz")
    public ResponseEntity<List<Integer>> generateQuestionsIdsForQuiz(@RequestParam String category) {
        return ResponseEntity.ok(questionService.generateQuestionsIdsForQuiz(category));
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionDto>> getQuestionsForQuiz(@RequestBody List<Integer> questionIds) {
        return ResponseEntity.ok(questionService.getQuestionsFromId(questionIds));
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<AnswerResponse> answers) {
        return ResponseEntity.ok(questionService.getScore(answers));
    }

}
