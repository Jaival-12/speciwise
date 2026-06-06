package com.example.speciwise.controller;

import com.example.speciwise.dto.QuizInput;
import com.example.speciwise.model.QuizResponse;
import com.example.speciwise.repository.QuizRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class QuizController {

    private static final Logger logger = LoggerFactory.getLogger(QuizController.class);

    @Autowired
    private QuizRepository quizRepo;

    private static final Map<String, Map<String, Integer>> WEIGHTAGE = new HashMap<>() {{
        put("Solving logic puzzles", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Automating boring tasks", Map.of("CC", 1, "AA", 2, "AE", 3, "CL", 1, "CY", 1, "BD", 1, "BC", 2));
        put("Analyzing patterns in data", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Making intelligent systems", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 2));
        put("Creating secure systems", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Algorithms and computation", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 2));
        put("Internet and cloud services", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 2));
        put("Data trends and analysis", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Neural networks and AI", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Data privacy and encryption", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("A code compiler", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("A cloud-based file app", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 2, "BC", 2));
        put("A movie recommendation system", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("A self-learning chatbot", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("A secure login system", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("I enjoy complex math", Map.of("CC", 3, "AA", 2, "AE", 2, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Basic math is fine", Map.of("CC", 2, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("I love using stats to find trends", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Math helps me understand AI", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("I use it only when necessary", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Technical, deep logic", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Real-world scaling issues", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("Predicting behavior using data", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Creating intelligent machines", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Preventing digital attacks", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Improve speed and efficiency", Map.of("CC", 3, "AA", 1, "AE", 2, "CL", 2, "CY", 1, "BD", 1, "BC", 1));
        put("Work over the internet", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 2));
        put("Show trends or insights", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Learn over time", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Offer strong protection", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("New programming languages", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Big tech infrastructure updates", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("Big data trends or analytics", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("New AI innovations", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Recent hacking attempts", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Focused and solo", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Distributed team environment", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("With data at hand", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Creative and experimental", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Carefully and cautiously", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Code a new system", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Set up servers and APIs", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 2, "BC", 2));
        put("Visualize patterns", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Make systems smart", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY PE", 1, "BD", 2, "BC", 1));
        put("Encrypt and protect data", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Software engineer", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("DevOps/cloud architect", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("Data analyst", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("AI/ML engineer", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Security specialist", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Logical thinking", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Large-scale tech impact", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("Finding answers in data", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Mimicking human intelligence", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Securing critical systems", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Inefficient code", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Poor internet speed", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("Messy data", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Repetitive tasks", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Data breaches", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Yes, in computer science", Map.of("CC", 3, "AA", 2, "AE", 2, "CL", 2, "CY", 2, "BD", 2, "BC", 2));
        put("Maybe, in cloud or networking", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 3, "CY", 1, "BD", 1, "BC", 2));
        put("Possibly, in data science", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Definitely, in AI/ML", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Yes, in cybersecurity", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 3, "BD", 1, "BC", 3));
        put("Fast innovation pace", Map.of("CC", 2, "AA", 2, "AE", 2, "CL", 2, "CY", 2, "BD", 2, "BC", 2));
        put("Everything is moving to the cloud", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 3, "CY", 1, "BD", 1, "BC", 2));
        put("Data is becoming powerful", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("AI is changing lives", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("We need better protection", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 3));
        put("Lead programmer", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Deployment or systems setup", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 3, "CY", 1, "BD", 2, "BC", 2));
        put("Analyst or presenter", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Design logic or AI behavior", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Security checker or troubleshooter", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 3, "BD", 1, "BC", 3));
        put("The logic", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Speed and reliability", Map.of("CC", 2, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 1, "BC", 2));
        put("User behavior insights", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Personalization", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Data protection", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 3, "BD", 1, "BC", 3));
        put("How things work", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("How systems connect", Map.of("CC", 1, "AA", 1, "AE", 2, "CL", 3, "CY", 1, "BD", 1, "BC", 2));
        put("How data tells stories", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("How machines think", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("How to protect systems", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 3, "BD", 1, "BC", 3));
        put("Compete in coding contests", Map.of("CC", 3, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 1));
        put("Set up servers", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 1, "BD", 1, "BC", 2));
        put("Play with datasets", Map.of("CC", 1, "AA", 3, "AE", 1, "CL", 1, "CY", 1, "BD", 3, "BC", 1));
        put("Train a chatbot", Map.of("CC", 1, "AA", 3, "AE", 3, "CL", 1, "CY", 1, "BD", 2, "BC", 1));
        put("Try ethical hacking", Map.of("CC", 1, "AA", 1, "AE", 1, "CL", 1, "CY", 3, "BD", 1, "BC", 3));
    }};

    @PostMapping("/suggest")
    public ResponseEntity<String> suggestSpecialization(@RequestBody QuizInput input) {
        try {
            logger.info("Received quiz answers: {}", input);
            if (input == null) {
                logger.error("QuizInput is null");
                return ResponseEntity.badRequest().body("{\"error\":\"QuizInput cannot be null\"}");
            }
            if (input.getAnswers() == null || input.getAnswers().isEmpty()) {
                logger.error("Answers map is null or empty: {}", input);
                return ResponseEntity.badRequest().body("{\"error\":\"Answers cannot be null or empty\"}");
            }

            Map<String, Integer> scores = new HashMap<>();
            scores.put("CC", 0);
            scores.put("AA", 0);
            scores.put("AE", 0);
            scores.put("CL", 0);
            scores.put("CY", 0);
            scores.put("BD", 0);
            scores.put("BC", 0);

            for (Map.Entry<String, String> entry : input.getAnswers().entrySet()) {
                String answer = entry.getValue();
                if (answer == null || answer.trim().isEmpty()) {
                    logger.warn("Skipping null or empty answer for question: {}", entry.getKey());
                    continue;
                }
                Map<String, Integer> weights = WEIGHTAGE.getOrDefault(answer.trim(), new HashMap<>());
                if (weights.isEmpty()) {
                    logger.warn("No weightage found for answer: {}", answer);
                }
                for (Map.Entry<String, Integer> weight : weights.entrySet()) {
                    scores.compute(weight.getKey(), (k, v) -> (v == null ? 0 : v) + weight.getValue());
                }
            }

            logger.info("Calculated scores: {}", scores);

            int totalScore = scores.values().stream().mapToInt(Integer::intValue).sum();
            logger.info("Total score: {}", totalScore);

            Map<String, Double> pieChart = new HashMap<>();
            if (totalScore == 0) {
                logger.warn("Total score is zero, returning default percentages");
                pieChart.put("CC", 14.29);
                pieChart.put("AA", 14.29);
                pieChart.put("AE", 14.29);
                pieChart.put("CL", 14.29);
                pieChart.put("CY", 14.29);
                pieChart.put("BD", 14.29);
                pieChart.put("BC", 14.25);
            } else {
                for (Map.Entry<String, Integer> score : scores.entrySet()) {
                    pieChart.put(score.getKey(), Math.round((score.getValue() * 100.0 / totalScore) * 100.0) / 100.0);
                }
            }

            logger.info("Pie chart percentages: {}", pieChart);

            ObjectMapper mapper = new ObjectMapper();
            String suggestionJson = mapper.writeValueAsString(pieChart);
            String answersJson = mapper.writeValueAsString(input.getAnswers());

            try {
                QuizResponse response = new QuizResponse(answersJson, suggestionJson);
                quizRepo.save(response);
                logger.info("Saved quiz response to database: {}", response);
            } catch (Exception e) {
                logger.error("Failed to save to database: {}", e.getMessage(), e);
                // Continue to return response even if DB save fails
            }

            return ResponseEntity.ok(suggestionJson);
        } catch (Exception e) {
            logger.error("Error processing quiz: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().body("{\"error\":\"Internal server error: " + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/results")
    public ResponseEntity<String> getLatestResult() {
        try {
            QuizResponse latest = quizRepo.findTopByOrderByIdDesc();
            logger.info("Fetched latest result: {}", latest);
            return ResponseEntity.ok(latest != null ? latest.getSuggestion() : "{}");
        } catch (Exception e) {
            logger.error("Error fetching latest result: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().body("{\"error\":\"Internal server error: " + e.getMessage() + "\"}");
        }
    }
}