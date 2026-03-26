package com.mft.notification.common.controller;

import com.mft.notification.common.dto.request.UserCreateRQ;
import com.mft.notification.common.dto.request.UserUpdateRQ;
import com.mft.notification.common.dto.response.UserRS;
import com.mft.notification.common.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserRS create(@Valid @RequestBody UserCreateRQ request) {
        return userService.create(request);
    }

    @GetMapping("/{id}")
    public UserRS getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping
    public List<UserRS> getAll() {
        return userService.getAll();
    }

    @PutMapping("/{id}")
    public UserRS update(@PathVariable Long id, @Valid @RequestBody UserUpdateRQ request) {
        return userService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

}