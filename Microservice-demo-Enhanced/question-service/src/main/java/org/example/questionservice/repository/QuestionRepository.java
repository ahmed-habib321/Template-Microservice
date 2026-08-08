package org.example.questionservice.repository;


import org.example.questionservice.model.question;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<question,Integer> {

    Optional<List<question>> findAllByCategory(String category);

    @Query("SELECT q from question q where q.category = :category ORDER BY Random() limit :limit")
    Optional<List<question>> getRandomQuestionsIdByCategory(String category, int limit);
}
