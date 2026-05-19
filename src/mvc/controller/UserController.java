package mvc.controller;

import mvc.model.dto.CreateUserDto;
import mvc.model.dto.UpdateRequestDto;
import mvc.model.dto.UserResponseDto;
import mvc.service.UserService;
import mvc.service.UserServiceImpl;
import mvc.utils.APIResponseTemplate;

import java.time.LocalDate;
import java.util.List;

public class UserController {

    private final UserService userService =
            new UserServiceImpl();

    public APIResponseTemplate<UserResponseDto>
    createUser(CreateUserDto createUserDto) {

        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Created user successfully :)")
                .timeStamp(LocalDate.now())
                .data(userService.createdUser(createUserDto))
                .build();
    }

    public APIResponseTemplate<List<UserResponseDto>>
    getAllUsers() {

        return APIResponseTemplate.<List<UserResponseDto>>builder()
                .status(200)
                .message("Get all users successfully :)")
                .timeStamp(LocalDate.now())
                .data(userService.getAllUser())
                .build();
    }

    public APIResponseTemplate<UserResponseDto>
    getUserByUuid(String uuid) {

        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Get user successfully :)")
                .timeStamp(LocalDate.now())
                .data(userService.getUserByUuid(uuid))
                .build();
    }

    public APIResponseTemplate<UserResponseDto>
    updateUserByUuid(
            String uuid,
            UpdateRequestDto updateRequestDto
    ) {

        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Updated user successfully :)")
                .timeStamp(LocalDate.now())
                .data(userService.updateUserByUuid(
                        uuid,
                        updateRequestDto
                ))
                .build();
    }

    public APIResponseTemplate<Integer>
    deleteUserByUuid(String uuid) {

        return APIResponseTemplate.<Integer>builder()
                .status(200)
                .message("Deleted user successfully :)")
                .timeStamp(LocalDate.now())
                .data(userService.deleteUserByUuid(uuid))
                .build();
    }

    public APIResponseTemplate<List<UserResponseDto>>
    searchUserByName(String name) {

        return APIResponseTemplate.<List<UserResponseDto>>builder()
                .status(200)
                .message("Search user successfully :)")
                .timeStamp(LocalDate.now())
                .data(userService.searchUserByName(name))
                .build();
    }
}