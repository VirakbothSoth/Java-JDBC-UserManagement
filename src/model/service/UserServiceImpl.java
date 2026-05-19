package model.service;

import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import model.UserDao;
import model.User;

import mapper.UserMapper;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDao userDao = new UserDao();
    private final UserMapper userMapper = new UserMapper();
    @Override
    public UserResponseDto createUser(CreateUserDto createUserDto) {
        User user = userMapper.fromCreateUserDatoToUser(createUserDto);
        userDao.save(user);
        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        // using map to convert obj of User to UserResponseDto
//        List<User> users = userDao.findAll();
//        List<UserResponseDto> userResponseDto = new ArrayList<>();
//        for (User user: users) {
//            UserResponseDto userResponseDto = new UserResponseDto(
//                    user.getUuid(),user.getName(),user.getEmail(),user.getProfile()
//            );
//            userResponseDtos.add(userResponseDto);
//        }
        return userDao.findAll().stream()
                .map(userMapper::fromUserToUserResponseDto).toList();
    }

    @Override
    public UserResponseDto getUserByUuid(String uuid) {
        User user = userDao.findAll().stream()
                .filter(u->u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.fromUserToUserResponseDto(user);
    }

    @Override
    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto) {
        User user = userDao.findAll().stream()
                .filter(u->u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found"));
        userDao.update(user, updateRequestDto);
        return null;
    }

    @Override
    public UserResponseDto deleteUserByUuid(String uuid) {
        User userToDelete = userDao.findAll()
                .stream()
                .filter(u->u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(()->new RuntimeException("User not found"));
        userDao.remove(userToDelete);
        return userMapper.fromUserToUserResponseDto(userToDelete);
    }

    @Override
    public List<UserResponseDto> searchUserByName(String name) {
        return userDao.searchByName(name).stream()
                .map(userMapper::fromUserToUserResponseDto)
                .toList();
    }
}
