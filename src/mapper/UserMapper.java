package mapper;

import model.User;

import java.util.Random;
import java.util.UUID;

import model.dto.CreateUserDto;
import model.dto.UserResponseDto;

public class UserMapper {
    public User fromCreateUserDatoToUser(CreateUserDto createUserDto) {
        return new User(new Random().nextInt(999999),
                UUID.randomUUID().toString(),
                createUserDto.name().isBlank() ? "John Doe" : createUserDto.name(),
                createUserDto.email().isBlank() ? "unknown@mail.com" : createUserDto.email(),
                createUserDto.password().isBlank() ? "admin" : createUserDto.password(),
                "https://picsum.photos/200");
    }
    public UserResponseDto fromUserToUserResponseDto(User user) {
        return new UserResponseDto(user.getUuid(), user.getName(), user.getEmail(), user.getProfile());
    }
}
