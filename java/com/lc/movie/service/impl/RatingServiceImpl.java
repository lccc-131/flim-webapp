package com.lc.movie.service.impl;
import com.lc.movie.mapper.RatingMapper;
import com.lc.movie.pojo.Rating;
import com.lc.movie.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingMapper ratingMapper;

    @Override
    public Rating getByUserAndMovie(Long userId, Long movieId) {
        HashMap<String,Object> params = new HashMap<>();
        params.put("userId", userId);
        params.put("movieId", movieId);
        return ratingMapper.selectByUserAndMovie(params);
    }

    @Override
    @Transactional
    public void saveOrUpdate(Rating rating) {
        Rating exist = getByUserAndMovie(rating.getUserId(), rating.getMovieId());
        if (exist == null) {
            ratingMapper.insert(rating);
        } else {
            rating.setId(exist.getId());
            ratingMapper.update(rating);
        }
    }

    @Override
    public Double getAverageScore(Long movieId) {
        return ratingMapper.avgScoreByMovie(movieId);
    }
    @Override
    public List<Map<String, Object>> getMovieComments(Long movieId) {
        return ratingMapper.selectMovieComments(movieId);
    }

    @Override
    public int countMovieComments(Long movieId) {
        return ratingMapper.countMovieComments(movieId);

    }
}
