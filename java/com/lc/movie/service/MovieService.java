package com.lc.movie.service;

import com.lc.movie.pojo.Movie;
import java.util.List;

public interface MovieService {
    List<Movie> findAll();
    List<String>findAllTypes();
    Movie findById(Long id);
    void addMovie(Movie movie);
    void updateMovie(Movie movie);
    void deleteMovie(Long id);
    List<Movie>searchMovies(String keyword);
    // 根据类型推荐相似电影
    List<Movie> findSimilarMoviesByType(Long currentMovieId, String type, int limit);

    // 根据导演推荐相似电影
    List<Movie> findSimilarMoviesByDirector(Long currentMovieId, String director, int limit);

    //随机
    List<Movie> findRandomMovies(Long currentMovieId, int limit);

    // 综合推荐：优先按类型，其次按导演
    List<Movie> findSimilarMovies(Long movieId, int limit);
    // 获取高评分电影推荐
    List<Movie> findHighRatedMovies(int limit);
     List<Movie> findByType(String type);
}
