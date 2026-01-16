package com.lc.movie.service.impl;

import com.lc.movie.mapper.AdminMapper;
import com.lc.movie.pojo.Admin;
import com.lc.movie.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin login(String username, String password) {
        return adminMapper.login(username, password);
    }
}
