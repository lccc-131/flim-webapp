package com.lc.movie.service.impl;
import com.lc.movie.mapper.UserMapper;
import com.lc.movie.pojo.User;
import com.lc.movie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public UserServiceImpl(UserMapper userMapper){
        this.userMapper = userMapper;
    }

    @Override
    public User findByUsername(String username){
        return userMapper.selectByUsername(username);
    }

    @Override
    public User findById(Long id){ return userMapper.selectById(id); }

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    @Transactional
    public void register(User user, String rawPassword){
        String hashed = passwordEncoder.encode(rawPassword);
        user.setPasswordHash(hashed);
        if(user.getVip() == null) user.setVip(false);
        userMapper.insert(user);
    }

    @Override
    public boolean checkPassword(User user, String rawPassword){
        return passwordEncoder.matches(rawPassword, user.getPasswordHash());
    }

    @Override
    @Transactional
    public void update(User user){
        userMapper.update(user);
    }

    @Override
    public void delete(Long id) {

    }
}
