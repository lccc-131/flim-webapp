package com.lc.movie.mapper;

import com.lc.movie.pojo.Movie;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface MovieMapper {

    List<Movie> findAll();
    List<String> findAllTypes();

    Movie findById(@Param("id") Long id);

    List<Movie> findByType(@Param("type") String type);
    void addMovie(Movie movie);

    void updateMovie(Movie movie);

    void deleteMovie(@Param("id") Long id);
    List<Movie> search(String keyword);

    // 按类型推荐相似电影（需要：当前电影ID、类型、返回数量）
    List<Movie> findSimilarByType(@Param("excludeId") Long excludeId,
                                  @Param("type") String type,
                                  @Param("limit") int limit);

    // 按导演推荐相似电影（需要：当前电影ID、导演、返回数量）
    List<Movie> findSimilarByDirector(@Param("excludeId") Long excludeId,
                                      @Param("director") String director,
                                      @Param("limit") int limit);

    // 随机推荐电影（需要：当前电影ID、返回数量）
    List<Movie> findRandomMovies(@Param("excludeId") Long excludeId,
                                 @Param("limit") int limit);

        // 高评分电影推荐
        List<Movie> findHighRatedMovies(@Param("limit") int limit);


    }

