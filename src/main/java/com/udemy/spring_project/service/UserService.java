package com.udemy.spring_project.service;

import com.udemy.spring_project.dto.UserDto;
import com.udemy.spring_project.exception.UserNotFoundException;
import com.udemy.spring_project.exception.UserNotValidException;
import com.udemy.spring_project.model.*;
import com.udemy.spring_project.repository.*;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final ProfileRepository profileRepository;
    private final ModelMapper modelMapper = new ModelMapper();

    public UserService(UserRepository userRepository, CategoryRepository categoryRepository,
                       OrderRepository orderRepository,ProductRepository productRepository,
                       ProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.profileRepository = profileRepository;
    }

    public List<UserDto> getAllUsers() {

        List<User> users = userRepository.findAll();

        // For debugging purposes
//        List<Order> orders = orderRepository.findAll();
//        List<Product> products = productRepository.findAll();
//        List<Profile> profiles = profileRepository.findAll();
//        List<Category> categories = categoryRepository.findAll();

        List<UserDto> userDtos = new ArrayList<>();

        for (User user : users) {
            userDtos.add(modelMapper.map(user, UserDto.class));
        }

        return userDtos;
    }

    public void addUser(UserDto userDto) {
        if (userDto == null || userDto.getName() == null || userDto.getName().isBlank() || userDto.getAge() < 0) {
            throw new UserNotValidException();
        }
        User user = modelMapper.map(userDto, User.class);
        userRepository.save(user);
    }

    public void updateUser(Long index, UserDto userDto) {
        if (userRepository.existsById(index)) {
            userRepository.save(modelMapper.map(userDto, User.class));
        } else {
            throw new UserNotFoundException(index);
        }
    }

    public void deleteUser(Long index) {
        if (userRepository.existsById(index)) {
            userRepository.deleteById(index);
        } else {
            throw new UserNotFoundException(index);
        }
    }

    public boolean checkIfUserExists(String email) {
        return userRepository.existsUserByEmail(email);
    }

    public List<User> getUserByEmail(String email) {
        return userRepository.getUserByEmail(email);
    }

    public List<User> searchByEmailFragment(String email) {
        return userRepository.searchByEmailFragment(email);
    }

    @Transactional
    public void updateUserAgeByEmail(String email, Integer age) {
        userRepository.updateUserAgeByEmail(email, age);
    }
}
