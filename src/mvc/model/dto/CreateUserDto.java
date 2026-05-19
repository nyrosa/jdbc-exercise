package mvc.model.dto;

public record CreateUserDto(
        String name,
        String email,
        String password,
        String profile

) {}