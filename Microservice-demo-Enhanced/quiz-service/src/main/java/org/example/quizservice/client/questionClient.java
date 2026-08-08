package org.example.quizservice.client;

import org.example.quizservice.dto.AnswerResponse;
import org.example.quizservice.dto.QuestionDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "question-service", path = "/api/v1/question")
public interface questionClient {

    @GetMapping("generateQuiz")
    List<Integer> generateQuestionsIdsForQuiz(@RequestParam String category);

    @PostMapping("getQuestions")
    List<QuestionDto> getQuestionsForQuiz(@RequestBody List<Integer> questionIds);

    @PostMapping("getScore")
    Integer getScore(@RequestBody List<AnswerResponse> answers);
}
