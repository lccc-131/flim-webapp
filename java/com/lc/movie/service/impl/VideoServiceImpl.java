package com.lc.movie.service.impl;
import com.lc.movie.mapper.VideoMapper;
import com.lc.movie.pojo.Video;
import com.lc.movie.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

// VideoServiceImpl.java
@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoMapper videoMapper;

    @Override
    public Video findById(Long id) {
        return videoMapper.findById(id);
    }

    @Override
    public List<Video> findByMovieId(Long movieId) {
        return videoMapper.findByMovieId(movieId);
    }

    @Override
    @Transactional
    public void save(Video video) {
        videoMapper.insert(video);
    }

    @Override
    @Transactional
    public void update(Video video) {
        videoMapper.update(video);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        videoMapper.deleteById(id);
    }

    // ============ 业务方法实现 ============

    @Override
    @Transactional
    public Video uploadVideo(Long movieId, MultipartFile file, String title,
                             String resolution, Integer episode, String licenseInfo) {
        try {
            // 1. 验证文件
            if (file == null || file.isEmpty()) {
                throw new IllegalArgumentException("文件不能为空");
            }

            // 2. 验证文件类型
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("video/")) {
                throw new IllegalArgumentException("请上传视频文件（支持MP4、AVI、MKV等格式）");
            }

            // 3. 验证文件大小（限制2GB）
            long maxSize = 2L * 1024 * 1024 * 1024; // 2GB
            if (file.getSize() > maxSize) {
                throw new IllegalArgumentException("文件大小不能超过2GB");
            }

            // 4. 生成文件名和路径（这里需要依赖ServletContext，我们稍后修改）
            // 为了先让代码运行，我们假设文件已经保存，只操作数据库
            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }

            // 生成相对路径（实际项目中应该根据配置来）
            String fileName = "movie_" + movieId + "_" + System.currentTimeMillis() + fileExtension;
            String relativePath = "/static/videos/" + fileName;

            // 5. 创建Video对象
            Video video = new Video();
            video.setMovieId(movieId);
            video.setSourceType(fileExtension.isEmpty() ? "mp4" : fileExtension.substring(1).toLowerCase());
            video.setSourceUrl(relativePath);
            video.setResolution(resolution != null && !resolution.trim().isEmpty() ? resolution : "720p");

            // 这里应该调用FFmpeg等工具获取视频时长，暂时用默认值
            video.setDurationSeconds(0); // 可以后续通过异步任务更新

            video.setLicenseInfo(licenseInfo);
            video.setCanStream(true);

            // 6. 保存到数据库
            videoMapper.insert(video);

            // 7. 这里应该保存文件到磁盘（需要ServletContext）
            // saveFileToDisk(file, relativePath);

            return video;

        } catch (IllegalArgumentException e) {
            throw e; // 重新抛出业务异常
        } catch (Exception e) {
            throw new RuntimeException("视频上传失败: " + e.getMessage(), e);
        }
    }

    @Override
    public Video getMainVideo(Long movieId) {
        List<Video> videos = getPlaylist(movieId);
        return videos != null && !videos.isEmpty() ? videos.get(0) : null;

    }

    @Override
    public List<Video> getPlaylist(Long movieId) {
        return videoMapper.findStreamableByMovieId(movieId);
    }

    @Override
    public boolean canPlayVideo(Long videoId) {
        Video video = videoMapper.findById(videoId);
        return video != null && Boolean.TRUE.equals(video.getCanStream());
    }

    @Override
    public Map<String, Object> getVideoStats(Long movieId) {
        return videoMapper.findVideoStats(movieId);
    }

    @Override
    @Transactional
    public void deleteVideos(List<Long> videoIds) {
        videoMapper.deleteBatch(videoIds);
    }

    @Override
    @Transactional
    public void updateStreamStatus(Long videoId, boolean canStream) {
        videoMapper.updateStreamStatus(videoId, canStream);
    }
}