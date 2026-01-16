package com.lc.movie.service;

import com.lc.movie.pojo.Admin;

public interface AdminService {
    Admin login(String username, String password);
}
