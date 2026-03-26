package com.mft.notification.common.service;

import com.mft.notification.common.dto.request.UserCreateRQ;
import com.mft.notification.common.dto.request.UserUpdateRQ;
import com.mft.notification.common.dto.response.UserRS;
import com.mft.notification.common.entity.User;
import com.mft.notification.common.mapper.UserMapper;
import com.mft.notification.common.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserRS create(UserCreateRQ request) {
        validateCreate(request);

        User user = userMapper.toEntity(request);
        user.setActive(true);
        User savedUser = userRepository.save(user);

        return userMapper.toDto(savedUser);
    }

    public UserRS getById(Long id) {
        User user = findUserById(id);
        return userMapper.toDto(user);
    }

    public List<UserRS> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    public UserRS update(Long id, UserUpdateRQ request) {
        User user = findUserById(id);

        validateUpdate(id, request);

        user.setFullName(request.fullName());
        user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber());

        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }

    public void delete(Long id) {
        User user = findUserById(id);
        userRepository.delete(user);
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found. Id: " + id));
    }

    private void validateCreate(UserCreateRQ request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already exists: " + request.email());
        }

        if (request.phoneNumber() != null && !request.phoneNumber().isBlank()
                && userRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new RuntimeException("Phone number already exists: " + request.phoneNumber());
        }
    }

    private void validateUpdate(Long id, UserUpdateRQ request) {
        if (userRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new RuntimeException("Email already exists: " + request.email());
        }

        if (request.phoneNumber() != null && !request.phoneNumber().isBlank()
                && userRepository.existsByPhoneNumberAndIdNot(request.phoneNumber(), id)) {
            throw new RuntimeException("Phone number already exists: " + request.phoneNumber());
        }
    }
}