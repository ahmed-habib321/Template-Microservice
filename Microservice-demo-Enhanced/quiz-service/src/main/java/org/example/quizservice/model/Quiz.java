package org.example.quizservice.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Quiz {

    @Id
    private String Title;

    @ElementCollection
    private List<Integer> questionIds;
}
