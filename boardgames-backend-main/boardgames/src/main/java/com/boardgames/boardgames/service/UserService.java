package com.boardgames.boardgames.service;

import java.util.List;
import java.util.Optional;

import com.boardgames.boardgames.dto.LoginDTO;
import com.boardgames.boardgames.dto.UserDTO;
import com.boardgames.boardgames.model.User;

public interface UserService {

    User save(User user);

    User findByUsernameOrEmail(String login);

    Optional<User> findById(Long id);

    List<User> findAll();

    void deleteById(Long id);
}
