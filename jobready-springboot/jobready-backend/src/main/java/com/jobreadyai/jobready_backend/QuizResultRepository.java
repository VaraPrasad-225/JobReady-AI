
package com.jobreadyai.jobready_backend;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuizResultRepository extends JpaRepository<QuizResult, Long> {

    List<QuizResult> findByUserIdOrderByAttemptedAtDesc(Long userId);

}
