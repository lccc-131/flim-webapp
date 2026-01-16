package com.lc.movie.controller;

import com.lc.movie.pojo.Movie;
import com.lc.movie.pojo.Video;
import com.lc.movie.service.MovieService;
import com.lc.movie.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
@RequestMapping("/movies")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @Autowired
    private MovieService movieService;

    /**
     * 处理播放请求 - 直接重定向到外站视频
     * 访问: /movies/{movieId}/play
     */

    public List<Video> getVideoList(Long movieId) {
        return videoService.getPlaylist(movieId);
    }
}