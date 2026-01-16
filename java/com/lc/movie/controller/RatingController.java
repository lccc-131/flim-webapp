package com.lc.movie.controller;
import com.lc.movie.pojo.Rating;
import com.lc.movie.pojo.User;
import com.lc.movie.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/rating")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping("/submit")
    @ResponseBody
    public String submitRating(@RequestParam Long movieId,
                               @RequestParam(required=false) Double score,
                               @RequestParam(required=false) String likeLevel,
                               @RequestParam(required=false) String comment,
                               HttpSession session){
        User u = (User) session.getAttribute("currentUser");
        if (u == null) return "{\"status\":\"error\",\"msg\":\"请先登录\"}";
        Rating r = new Rating();
        r.setUserId(u.getId());
        r.setMovieId(movieId);
        r.setScore(score);
        r.setLikeLevel(likeLevel==null?"NORMAL":likeLevel);
        r.setComment(comment);
        ratingService.saveOrUpdate(r);
        return "{\"status\":\"ok\"}";
    }


}

