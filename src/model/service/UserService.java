package model.service;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;

import java.util.List;
// repository or DAO - data access object
public interface UserService {
    UserResponseDto createUser(CreateUserDto createUserDto);
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserByUuid(String uuid);
    UserResponseDto updateUserByUuid(String uuid,
                                     UpdateRequestDto updateRequestDto);
    UserResponseDto deleteUserByUuid(String uuid);
    List<UserResponseDto> searchUserByName(String name);
}
