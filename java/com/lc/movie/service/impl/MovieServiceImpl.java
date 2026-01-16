package com.lc.movie.service.impl;

import com.lc.movie.mapper.MovieMapper;
import com.lc.movie.pojo.Movie;
import com.lc.movie.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieMapper movieMapper;

    @Override
    public List<Movie> findAll() {
        return movieMapper.findAll();
    }

    @Override
    public List<String> findAllTypes() {
        return movieMapper.findAllTypes();
    }

    @Override
    public Movie findById(Long id) {
        return movieMapper.findById(id);
    }

    @Override
    public void addMovie(Movie movie) {
        movieMapper.addMovie(movie);
    }

    @Override
    public void updateMovie(Movie movie) {
        movieMapper.updateMovie(movie);
    }

    @Override
    public void deleteMovie(Long id) {
        movieMapper.deleteMovie(id);
    }

    @Override
    public List<Movie> searchMovies(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll(); // 如果关键词为空，返回所有电影
        }
        return movieMapper.search("%" + keyword.trim() + "%");
    }


        @Override
        public List<Movie> findSimilarMoviesByType(Long currentMovieId, String type, int limit) {
            if (type == null || type.trim().isEmpty()) {
                return movieMapper.findRandomMovies(currentMovieId, limit);
            }
            return movieMapper.findSimilarByType(currentMovieId, type, limit);
        }

        @Override
        public List<Movie> findSimilarMoviesByDirector(Long currentMovieId, String director, int limit) {
            if (director == null || director.trim().isEmpty()) {
                return movieMapper.findRandomMovies(currentMovieId, limit);
            }
            return movieMapper.findSimilarByDirector(currentMovieId, director, limit);
        }

    @Override
    public List<Movie> findRandomMovies(Long currentMovieId, int limit) {
        return  movieMapper.findRandomMovies(currentMovieId, limit);
    }

    @Override
        public List<Movie> findSimilarMovies(Long movieId, int limit) {
            // 获取当前电影
            Movie currentMovie = findById(movieId);
            if (currentMovie == null) {
                return Collections.emptyList();
            }

            // 优先按类型推荐
            if (currentMovie.getType() != null && !currentMovie.getType().trim().isEmpty()) {
                List<Movie> byType = findSimilarMoviesByType(movieId, currentMovie.getType(), limit);
                if (!byType.isEmpty()) {
                    return byType;
                }
            }

            // 其次按导演推荐
            if (currentMovie.getDirector() != null && !currentMovie.getDirector().trim().isEmpty()) {
                List<Movie> byDirector = findSimilarMoviesByDirector(movieId, currentMovie.getDirector(), limit);
                if (!byDirector.isEmpty()) {
                    return byDirector;
                }
            }

            // 都为空则返回随机推荐
            return movieMapper.findRandomMovies(movieId, limit);
        }

    @Override
    public List<Movie> findHighRatedMovies(int limit) {
        return movieMapper.findHighRatedMovies(limit);
    }

    @Override
    public List<Movie> findByType(String type) {
        return movieMapper.findByType(type);
    }
}


