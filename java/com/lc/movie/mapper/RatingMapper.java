package com.lc.movie.mapper;
import com.lc.movie.pojo.Rating;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;
public interface RatingMapper {
    Rating selectByUserAndMovie(Map<String,Object> params);
    int insert(Rating rating);
    int update(Rating rating);
    Double avgScoreByMovie(Long movieId);

    List<Map<String, Object>> selectMovieComments(@Param("movieId") Long movieId);

    // 新增方法：统计电影评论数量

    int countMovieComments(@Param("movieId") Long movieId);
}
