package com.boardgames.boardgames.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.boardgames.boardgames.dto.LoginDTO;
import com.boardgames.boardgames.dto.UserDTO;
import com.boardgames.boardgames.model.User;
import com.boardgames.boardgames.repository.UserRepository;
import com.boardgames.boardgames.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public User findByUsernameOrEmail(String login) {
        User user = userRepository.findByUsername(login).orElse(null);
        
        if (user == null) {
            user = userRepository.findByEmail(login).orElse(null);
        }
        
        return user;
    }
}
