package com.lc.movie.mapper;

import com.lc.movie.pojo.Admin;
import org.apache.ibatis.annotations.Param;

public interface AdminMapper {

    Admin login(@Param("username") String username,
                @Param("password") String password);
}
