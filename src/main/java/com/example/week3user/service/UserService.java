package com.example.week3user.service;

import com.example.week3user.model.User;
import com.example.week3user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public User createUser(User user)
    {
        return userRepository.save(user);
    }

    public List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id)
    {
        return userRepository.findById(id);
    }

    public User updateUser(Long id, User updatedUser)
    {
        return userRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedUser.getName());
                    existing.setEmail(updatedUser.getEmail());
                    existing.setAge(updatedUser.getAge());
                    return userRepository.save(existing);
                })
                .orElse(null);
    }

    public void deleteUser(Long id)
    {
        userRepository.deleteById(id);
    }
}
