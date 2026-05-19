package mvc.service;

import mvc.model.dto.CreateUserDto;
import mvc.model.dto.UpdateRequestDto;
import mvc.model.dto.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto createdUser(CreateUserDto createUserDto);
    List<UserResponseDto> getAllUser();
    UserResponseDto getUserByUuid(String uuid);
    UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto);
    int deleteUserByUuid(String uuid);
    List<UserResponseDto> searchUserByName(String name);
}
