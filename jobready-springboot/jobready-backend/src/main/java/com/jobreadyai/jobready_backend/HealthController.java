
package com.jobreadyai.jobready_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> health() {

        return Map.of(
            "application", "JobReady AI",
            "status", "Running",
            "message", "Backend is working successfully!"
        );
    }
}
