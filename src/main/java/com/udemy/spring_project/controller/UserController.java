package com.udemy.spring_project.controller;

import com.udemy.spring_project.dto.UserDto;
import com.udemy.spring_project.model.User;
import com.udemy.spring_project.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> usersDtos = userService.getAllUsers();
        return ResponseEntity.ok(usersDtos);
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<UserDto> getUser(@PathVariable int id) {
//        return ResponseEntity.ok(userService.getUser(id));
//    }

    @GetMapping("/exists/{email}")
    public ResponseEntity<Boolean> emailExists(@PathVariable String email) {
        return ResponseEntity.ok(userService.checkIfUserExists(email));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<User>> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    @GetMapping("/fragment/{email}")
    public ResponseEntity<List<User>> getAllByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.searchByEmailFragment(email));
    }

    @PutMapping("/update/email/{email}/age/{age}")
    public ResponseEntity<Void> updateUserAgeByEmail(@PathVariable String email, @PathVariable Integer age) {
        userService.updateUserAgeByEmail(email, age);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Void> addUser(@RequestBody UserDto userDto) {
        userService.addUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        userService.updateUser(id, userDto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
