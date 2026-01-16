package com.lc.movie.service;
import com.lc.movie.pojo.Rating;

import java.util.Map;
import java.util.List;


public interface RatingService {
    Rating getByUserAndMovie(Long userId, Long movieId);
    void saveOrUpdate(Rating rating);
    Double getAverageScore(Long movieId);
    // 新增方法：查询电影评论（带分页）
    List<Map<String, Object>> getMovieComments(Long movieId);

    // 新增方法：查询电影评论总数
    int countMovieComments(Long movieId);


}
