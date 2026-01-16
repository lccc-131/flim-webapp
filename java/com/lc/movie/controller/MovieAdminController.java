package com.lc.movie.controller;

import com.lc.movie.mapper.VideoMapper;
import com.lc.movie.pojo.Movie;
import com.lc.movie.pojo.Video;
import com.lc.movie.service.MovieService;
import com.lc.movie.util.FileUploadUtil;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/admin/movie")
public class MovieAdminController {

    @Autowired
    private MovieService movieService;

    @Autowired
    private ServletContext context;

    @Autowired
    private VideoMapper videoMapper;


    @GetMapping("/list")
    public String list(Model model) {
        List<Movie> movies = movieService.findAll();
        model.addAttribute("movies", movies);
        return "/admin/movie-list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "/admin/movie-add";
    }

    @PostMapping("/add")
    public String add(Movie movie,
                      @RequestParam("file") MultipartFile file,
                      @RequestParam(value = "sourceUrl", required = false) String sourceUrl,

                      HttpServletRequest request) {

        String uploadDir = context.getRealPath("/static/imgs/");
        String fileName = FileUploadUtil.saveFile(file, uploadDir);
        System.out.println(uploadDir);

        movie.setImg("/static/imgs/" + fileName);
        movieService.addMovie(movie);
        Long movieId = movie.getId();
        // 如果填写了视频地址，则保存到 videos 表
        if (sourceUrl != null && !sourceUrl.trim().isEmpty()) {
            Video video = new Video();
            video.setMovieId(movieId);
            video.setSourceUrl(sourceUrl.trim());

            video.setSourceType("REMOTE");   // 或 "THIRD_PARTY"
            video.setCanStream(true);          // 一般默认可播放
            video.setResolution("1080P");      // 可以给默认值
            video.setDurationSeconds(null);    // 不知道就 null
            video.setLicenseInfo(null);        // 没有就 null

            videoMapper.insert(video);
        }

        return "redirect:/admin/movie/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable long id, Model model) {
        model.addAttribute("movie", movieService.findById(id));
        Video video = videoMapper.findMainVideo(id);
        model.addAttribute("video", video);
        return "/admin/movie-edit";
    }

    @PostMapping("/update")
    public String update(Movie movie,
                         @RequestParam("file") MultipartFile file,
                            @RequestParam(value = "sourceUrl", required = false)String sourceUrl) {

        if (!file.isEmpty()) {
            String uploadDir = context.getRealPath("/static/imgs/");
            String fileName = FileUploadUtil.saveFile(file, uploadDir);
            movie.setImg("/static/imgs/" + fileName);
        }

        movieService.updateMovie(movie);
        if (sourceUrl != null && !sourceUrl.trim().isEmpty()) {

            Video video = videoMapper.findMainVideo(movie.getId());

            if (video == null) {
                // 没视频 → 新增
                video = new Video();
                video.setMovieId(movie.getId());
                video.setSourceType("REMOTE");
                video.setCanStream(true);
                video.setResolution("1080P");
            }

            video.setSourceUrl(sourceUrl.trim());
            videoMapper.insert(video); // ⚠️ 下面会解释
        }
        return "redirect:/admin/movie/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable long id) {
        movieService.deleteMovie(id);
        return "redirect:/admin/movie/list";
    }
}
