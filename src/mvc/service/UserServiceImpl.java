package mvc.service;

import mvc.exception.UserNotFoundException;
import mvc.mapper.UserMapper;
import mvc.model.User;
import mvc.model.UserDao;
import mvc.model.dto.CreateUserDto;
import mvc.model.dto.UpdateRequestDto;
import mvc.model.dto.UserResponseDto;

import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDao();

    private final UserMapper userMapper = new UserMapper();

    @Override
    public UserResponseDto createdUser(CreateUserDto createUserDto) {
        // create user
        // map from CreateUserDto to User - mapping
        User user = userMapper.fromCreateUserDtotoUser(createUserDto );
        userDao.save(user);

        // map from user to UserResponseDto to get the data
        UserResponseDto userResponseDto = userMapper.fromUserToUserResponseDto(user);
        return userResponseDto;
    }

    @Override
    public List<UserResponseDto> getAllUser() {
        return userDao.findAll()
                .stream()
                .map(userMapper::fromUserToUserResponseDto)
                .toList();
    }

    @Override
    public UserResponseDto getUserByUuid(String uuid) {
        User user = userDao.findAll()
                .stream()
                .filter(u -> u.getUuid().trim().equals(uuid.trim()))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("User not found with UUID: " + uuid));
        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto) {
        User user = userDao.findAll()
                .stream()
                .filter(u -> u.getUuid().trim().equals(uuid.trim()))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("User not found with UUID: " + uuid));

        user.setName(updateRequestDto.name());
        user.setEmail(updateRequestDto.email());
        user.setPassword(updateRequestDto.password());
        user.setProfile(updateRequestDto.profile());

        User updateUser = userDao.update(user);

        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public int deleteUserByUuid(String uuid) {
        User user = userDao.findAll()
                .stream()
                .filter(u -> u.getUuid().trim().equals(uuid.trim()))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("User not found with UUID: " + uuid));
        userDao.remove(user);
        return 1;
    }

    @Override
    public List<UserResponseDto> searchUserByName(String name) {
        return userDao.findAll()
                .stream()
                .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()))
                .map(userMapper::fromUserToUserResponseDto)
                .toList();

    }

//    @Override
//    public UserResponseDto createdUser(CreateUserDto dto) {
//

//        User user = User.builder()
//                .id(new Random().nextInt(999999))
//                .uuid(UUID.randomUUID().toString())
//                .name(dto.name())
//                .email(dto.email())
//                .password(dto.password())
//                .profile("https://i.pinimg.com/736x/9e/83/75/9e837528f01cf3f42119c5aeeed1b336.jpg")
//                .build();
//        userDao.save(user);
//        return map(user);
//    }
//
//    @Override
//    public List<UserResponseDto> getAllUser() {
//        return userDao.findAll()
//                .stream()
//                .map(this::map)
//                .toList();

//        // using map to convert object to userResponseDto
//        List<User> users = userDao.findAll();
//        List<UserResponseDto> userResponseDtos = new ArrayList<>();
//        for(User user: users) {
//            UserResponseDto userResponseDto = new UserResponseDto(
//                    user.getUuid(),
//                    user.getName(),
//                    user.getEmail(),
//                    user.getProfile()
//            );
//        }
//    }
//
//    @Override
//    public UserResponseDto getUserByUuid(String uuid) {
//        return userDao.findAll()
//                .stream()
//                .filter(user -> user.getUuid().equals(uuid))
//                .map(this::map)
//                .findFirst()
//                .orElse(null);
//    }
//
//    @Override
//    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto dto) {
//
//        return userDao.findAll()
//                .stream()
//                .filter(user -> user.getUuid().equals(uuid))
//                .findFirst()
//                .map(user -> {
//                    user.setName(dto.name());
//                    user.setEmail(dto.email());
//                    user.setPassword(dto.password());
//                    user.setProfile(dto.profile());
//
//                    return map(user);
//                })
//                .orElse(null);
//    }
//
//    @Override
//    public int deleteUserByUuid(String uuid) {
//
//        return userDao.delete(uuid);
//    }
//
//    @Override
//    public List<UserResponseDto> searchUserByName(String name) {
//        return userDao.findAll()
//                .stream()
//                .filter(user ->
//                        user.getName().toLowerCase()
//                                .contains(name.toLowerCase()))
//                .map(this::map)
//                .toList();
//    }
//
//    // other method for mapping the userDto
//    private UserResponseDto map(User user) {
//        return new UserResponseDto(
//                user.getUuid(),
//                user.getName(),
//                user.getEmail(),
//                user.getProfile()
//        );
//    }
}