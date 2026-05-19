package mvc.mapper;

import mvc.model.User;
import mvc.model.dto.CreateUserDto;
import mvc.model.dto.UserResponseDto;

import java.util.Random;
import java.util.UUID;

public class UserMapper {
    public User fromCreateUserDtotoUser (CreateUserDto createUserDto){
        return new User(new Random().nextInt(999999),
                UUID.randomUUID().toString(),
                createUserDto.name(),
                createUserDto.email(),
                createUserDto.password(),
                "https://i.pinimg.com/1200x/82/4c/69/824c69972bb33aeafc424b39c9f93bce.jpg"

        );
    }

    public UserResponseDto fromUserToUserResponseDto(User user) {
        return new UserResponseDto(
                user.getUuid(),
                user.getName(),
                user.getEmail(),
                user.getProfile());
    }
}