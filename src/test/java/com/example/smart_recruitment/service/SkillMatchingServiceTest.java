
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.repository.JobRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class SkillMatchingServiceTest {

    @Mock
    private CandidateRepository candidateRepository;

    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private SkillMatchingService service;


    @Test
    void shouldCalculateMatchPercentage() {

        double result = service.calculateMatchScore(
                "Java, SQL, Spring Boot",
                "Java, SQL, MySQL, Spring Boot"
        );

        assertEquals(75.0, result, 0.001);
    }


    @Test
    void shouldReturn100WhenAllSkillsMatch() {

        double result = service.calculateMatchScore(
                "Java, SQL, MySQL",
                "Java, SQL, MySQL"
        );

        assertEquals(100.0, result, 0.001);
    }


    @Test
    void shouldReturn0WhenNoSkillsMatch() {

        double result = service.calculateMatchScore(
                "Java, SQL",
                "Python, React"
        );

        assertEquals(0.0, result, 0.001);
    }


    @Test
    void shouldNotCountDuplicateSkills() {

        double result = service.calculateMatchScore(
                "Java, Java, SQL, MySQL",
                "Java, SQL, MySQL, Spring Boot"
        );

        assertEquals(75.0, result, 0.001);
    }


    @Test
    void shouldReturn0WhenRequiredSkillsAreEmpty() {

        double result = service.calculateMatchScore(
                "Java, SQL, MySQL",
                ""
        );

        assertEquals(0.0, result, 0.001);
    }

}
