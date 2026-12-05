
package com.jobreadyai.jobready_backend;

public record RegisterRequest(
    String fullName,
    String email,
    String password
) {
}
