package com.lc.movie.mapper;
import com.lc.movie.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    User selectById(Long id);
    List<User> findAll();

    User selectByUsername(String username);
    int insert(User user);
    int update(User user);
    int deleteById(@Param("id") Long id);
}
