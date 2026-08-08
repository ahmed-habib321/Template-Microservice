package org.example.quizservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.quizservice.dto.AnswerResponse;
import org.example.quizservice.dto.QuestionDto;
import org.example.quizservice.dto.QuizDto;
import org.example.quizservice.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quiz")
@RequiredArgsConstructor
public class quizController {


    private final QuizService quizService;

    @PostMapping
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto) {
        quizService.createQuiz(quizDto.Category(),quizDto.Title());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("{title}")
    public ResponseEntity<List<QuestionDto>> getQuiz(@PathVariable String title){
        return ResponseEntity.ok(quizService.getQuizQuestions(title));
    }

    @PostMapping("Submit")
    public ResponseEntity<Integer> submitQuiz(@RequestBody List<AnswerResponse> responses){
        return ResponseEntity.ok(quizService.getResult(responses));
    }
}
