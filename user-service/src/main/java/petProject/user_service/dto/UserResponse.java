package petProject.user_service.dto;

public record UserResponse (
        String firstName,
        String lastName,
        int age,
        String email,
        String phoneNumber,
        String role,
        String status
) {}