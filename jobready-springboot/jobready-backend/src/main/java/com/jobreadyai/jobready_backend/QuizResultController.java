
package com.jobreadyai.jobready_backend;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin(origins = "*")
public class QuizResultController {

    private final QuizResultRepository quizResultRepository;
    private final UserRepository userRepository;

    public QuizResultController(
            QuizResultRepository quizResultRepository,
            UserRepository userRepository) {
        this.quizResultRepository = quizResultRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<?> saveResult(
            @PathVariable Long userId,
            @RequestBody Map<String, Object> request) {

        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        try {
            int score = Integer.parseInt(request.get("score").toString());
            int total = Integer.parseInt(request.get("totalQuestions").toString());

            if (total <= 0 || score < 0 || score > total) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Invalid quiz score"));
            }

            QuizResult quizResult = new QuizResult();
            quizResult.setUser(userOptional.get());
            quizResult.setScore(score);
            quizResult.setTotalQuestions(total);
            quizResult.setPercentage((score * 100.0) / total);

            QuizResult saved = quizResultRepository.save(quizResult);

            return ResponseEntity.ok(Map.of(
                    "message", "Quiz result saved successfully!",
                    "id", saved.getId(),
                    "score", saved.getScore(),
                    "totalQuestions", saved.getTotalQuestions(),
                    "percentage", saved.getPercentage()
            ));

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Invalid quiz result data"));
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getResults(@PathVariable Long userId) {

        if (!userRepository.existsById(userId)) {
            return ResponseEntity.notFound().build();
        }

        List<QuizResult> results =
                quizResultRepository.findByUserIdOrderByAttemptedAtDesc(userId);

        List<Map<String, Object>> response = new ArrayList<>();

        for (QuizResult item : results) {
            Map<String, Object> row = new HashMap<>();
            row.put("id", item.getId());
            row.put("score", item.getScore());
            row.put("totalQuestions", item.getTotalQuestions());
            row.put("percentage", item.getPercentage());
            row.put("attemptedAt", item.getAttemptedAt());
            response.add(row);
        }

        return ResponseEntity.ok(response);
    }
}
