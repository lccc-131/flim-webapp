package com.lc.movie.controller;

import com.lc.movie.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.List;

@ControllerAdvice
public class GlobalDataController {

    @Autowired
    private MovieService movieService;

    /**
     * 为所有页面添加 movieTypes 属性
     */
    @ModelAttribute("movieTypes")
    public List<String> movieTypes() {
        return movieService.findAllTypes();
    }
}