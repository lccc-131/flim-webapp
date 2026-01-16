package com.lc.movie.service;
import com.lc.movie.pojo.User;

import java.util.List;

public interface UserService {
    User findByUsername(String username);
    User findById(Long id);
    List<User> findAll();
    void register(User user, String rawPassword);
    boolean checkPassword(User user, String rawPassword);
    void update(User user);
    void delete(Long id);
}
