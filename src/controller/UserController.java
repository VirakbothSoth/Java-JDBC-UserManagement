package controller;

import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import model.service.UserService;
import model.service.UserServiceImpl;
import utils.APIResponseTemplate;

import java.time.LocalDate;
import java.util.List;

public class UserController {
    private final UserService userService = new UserServiceImpl();
    public APIResponseTemplate<UserResponseDto> createUser(CreateUserDto createUserDto) {
        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .data(userService.createUser(createUserDto))
                .timeStamp(LocalDate.now())
                .build();
//        return new APIResponseTemplate<UserResponseDto>(
//                200,
//                "Create user successfully",
//                LocalDate.now(),
//                userService.createUser(createUserDto)
//        );
    }
    public APIResponseTemplate<List<UserResponseDto>> getAllUsers() {
        return new APIResponseTemplate<>(
                200,
                "Get all users successfully",
                LocalDate.now(),
                userService.getAllUsers()
        );
    }
    public APIResponseTemplate<UserResponseDto> getUserByUuid(String uuid) {
        return new APIResponseTemplate<> (
                200,
                "Get specific user successful",
                LocalDate.now(),
                userService.getUserByUuid(uuid)
        );
    }
    public APIResponseTemplate<UserResponseDto> updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto) {
         return APIResponseTemplate.<UserResponseDto>builder()
                 .status(200)
                 .message("Update user successful")
                 .data(userService.updateUserByUuid(uuid,updateRequestDto))
                 .timeStamp(LocalDate.now())
                 .build();
//        return new APIResponseTemplate<> (
//                200,"Update user successful",LocalDate.now(),userService.updateUserByUuid(uuid, updateRequestDto)
//        );
    }
    public APIResponseTemplate<List<UserResponseDto>> searchByName(String name){
        return APIResponseTemplate.<List<UserResponseDto>>builder()
                .status(200)
                .message("User search successful")
                .timeStamp(LocalDate.now())
                .data(userService.searchUserByName(name))
                .build();
    }
    public APIResponseTemplate<UserResponseDto> deleteUserByUuid(String uuid) {
        return new APIResponseTemplate<> (
                200,
                "Deleted user successfully",
                LocalDate.now(),
                userService.deleteUserByUuid(uuid)
        );
    }
}
