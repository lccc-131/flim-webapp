// VideoService.java
package com.lc.movie.service;

import com.lc.movie.pojo.Video;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface VideoService {


    Video findById(Long id);
    List<Video> findByMovieId(Long movieId);
    void save(Video video);
    void update(Video video);
    void deleteById(Long id);

    // ============ 业务方法声明 ============

    /**
     * 上传视频并保存到数据库
     */
    Video uploadVideo(Long movieId, MultipartFile file, String title,
                      String resolution, Integer episode, String licenseInfo);

    /**
     * 获取电影的主视频（第一个可播放视频）
     */
    Video getMainVideo(Long movieId);

    /**
     * 获取电影的播放列表（按集数排序）
     */
    List<Video> getPlaylist(Long movieId);

    /**
     * 验证视频是否可以播放
     */
    boolean canPlayVideo(Long videoId);

    /**
     * 获取视频统计信息
     */
    Map<String, Object> getVideoStats(Long movieId);

    /**
     * 批量删除视频
     */
    void deleteVideos(List<Long> videoIds);

    /**
     * 更新视频播放状态
     */
    void updateStreamStatus(Long videoId, boolean canStream);

}