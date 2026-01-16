package com.lc.movie.controller;

import com.lc.movie.pojo.Movie;
import com.lc.movie.pojo.Video;
import com.lc.movie.pojo.User;
import com.lc.movie.service.MovieService;
import com.lc.movie.service.RatingService;
import com.lc.movie.mapper.VideoMapper;
import com.lc.movie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    private VideoMapper videoMapper;

    @Autowired
    private RatingService ratingService;

    @Autowired
    private UserService userService;

    // 保留一个主要的列表方法，统一使用 "movies" 作为属性名
    @GetMapping("")
    public String list(Model model){
        List<Movie> movies = movieService.findAll();
        model.addAttribute("movies", movies);
        List<String> typeList = movieService.findAllTypes();
        model.addAttribute("typeList", typeList);
        model.addAttribute("searchMode", false); // 添加搜索模式标记
        model.addAttribute("currentType", null);
        return "movie-list";
    }

    @GetMapping("/movie-list")
    public String movieList(Model model){
        // 直接重定向到主列表页，避免代码重复
        return "redirect:/movies";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, HttpSession session){
        Movie m = movieService.findById(id);
        if (m == null) return "redirect:/movies";
        model.addAttribute("movie", m);

        List<Video> videos = videoMapper.selectByMovieId(id);
        model.addAttribute("videos", videos);

        // 获取相似电影推荐（3部）
        List<Movie> similarMovies = movieService.findSimilarMovies(id, 3);
        model.addAttribute("similarMovies", similarMovies);
        List<Movie> randomMovies = movieService.findRandomMovies(id,3);
        model.addAttribute("randomMovies", randomMovies);
        //高分
        List<Movie> highRatedMovies = movieService.findHighRatedMovies(3);
        model.addAttribute("highRatedMovies", highRatedMovies);

        Double avg = ratingService.getAverageScore(id);
        model.addAttribute("avgScore", avg==null? "暂无评分": String.format("%.1f", avg));

        List<Map<String, Object>> comments = ratingService.getMovieComments(id);
        model.addAttribute("comments", comments);

        User current = (User) session.getAttribute("currentUser");
        model.addAttribute("currentUser", current);
        return "movie-detail";
    }

    // 添加一个方法处理 /movie/detail 路径，保持兼容性
    @GetMapping("/movie/detail")
    public String movieDetail(@RequestParam long id, Model model, HttpSession session) {
        return detail(id, model, session);
    }

    // 添加搜索方法
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        List<Movie> movies = movieService.searchMovies(keyword);
        model.addAttribute("movies", movies);
        model.addAttribute("typeList", movieService.findAllTypes());
        model.addAttribute("keyword", keyword);
        model.addAttribute("resultCount", movies.size());
        model.addAttribute("searchMode", true); // 标记为搜索模式
        return "movie-list"; // 复用电影列表页面
    }
    // 高评分电影页面
    @GetMapping("/top-rated")
    public String topRatedMovies(Model model) {
        List<Movie> topMovies = movieService.findHighRatedMovies(12);
        model.addAttribute("movies", topMovies);
        model.addAttribute("typeList", movieService.findAllTypes());
        model.addAttribute("title", "高分电影推荐");
        return "movie-list"; // 复用电影列表页面
    }
    // 按类型筛选
    @GetMapping("/type/{type}")
    public String moviesByType(@PathVariable String type, Model model) {
        List<Movie> movies = movieService.findByType(type);
        model.addAttribute("movies", movies);
        model.addAttribute("typeList", movieService.findAllTypes());

        model.addAttribute("title", type + "类型电影");

        model.addAttribute("currentType", type);
        return "movie-list";
    }

    /**
     * 处理播放请求 - 直接重定向到外站视频
     * 访问: /movies/{movieId}/play
     */
    @GetMapping("/{movieId}/play")
    public String playMovie(@PathVariable Long movieId,
                            HttpServletRequest request) {
        try {
            HttpSession session = request.getSession();

            // 1. 检查用户登录
            User currentUser = (User) session.getAttribute("currentUser");
            if (currentUser == null) {
                // 未登录，跳转到登录页
                return "redirect:/auth/login?redirect=/movies/" + movieId + "/play";
            }

            // 2. 获取电影信息
            Movie movie = movieService.findById(movieId);
            if (movie == null) {
                return "redirect:/movies";
            }

            // 3. 获取视频列表
            List<Video> videos = videoMapper.selectByMovieId(movieId);
            if (videos == null || videos.isEmpty()) {
                session.setAttribute("playError", "该电影暂无播放资源");
                return "redirect:/movies/" + movieId;
            }

            // 4. 获取第一个视频的source_url
            Video video = videos.get(0);
            String sourceUrl = video.getSourceUrl();

            // 5. 如果source_url为空，返回错误
            if (sourceUrl == null || sourceUrl.trim().isEmpty()) {
                session.setAttribute("playError", "视频链接无效");
                return "redirect:/movies/" + movieId;
            }

            // 6. 确保source_url是完整的URL
            sourceUrl = ensureFullUrl(sourceUrl);

            // 7. 直接重定向到外站视频
            return "redirect:" + sourceUrl;

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("playError", "播放失败: " + e.getMessage());
            return "redirect:/movies/" + movieId;
        }
    }

    /**
     * 确保URL是完整的（包含协议）
     */
    private String ensureFullUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            return url;
        }

        url = url.trim();

        // 如果已经是完整URL（包含http://或https://），直接返回
        if (url.startsWith("http://") || url.startsWith("https://")) {
            return url;
        }

        // 如果是本地文件路径，添加contextPath
        if (url.startsWith("/")) {
            return "http://localhost:8080" + url;  // 或者从配置中获取域名
        }

        // 其他情况，默认添加https://
        return "https://" + url;
    }
}