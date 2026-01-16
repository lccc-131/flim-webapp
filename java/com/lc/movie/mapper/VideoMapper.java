package com.lc.movie.mapper;
import com.lc.movie.pojo.Video;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface VideoMapper {
    List<Video> selectByMovieId(Long movieId);

        // ============ 基础CRUD方法（与Service方法对应）============

        /**
         * 根据ID查询视频 - 对应Service的findById
         */
        Video findById(@Param("id") Long id);

        /**
         * 查询电影的所有视频 - 对应Service的findByMovieId
         */
        List<Video> findByMovieId(@Param("movieId") Long movieId);

        /**
         * 插入视频 - 对应Service的save
         */
        int insert(Video video);

        /**
         * 更新视频信息 - 对应Service的update
         */
        int update(Video video);

        /**
         * 根据ID删除视频 - 对应Service的deleteById
         */
        int deleteById(@Param("id") Long id);

        // ============ 业务查询方法 ============

        /**
         * 查询电影的所有可播放视频
         */
        List<Video> findStreamableByMovieId(@Param("movieId") Long movieId);

        /**
         * 查询电影的主视频（第一个可播放视频）
         */
        Video findMainVideo(@Param("movieId") Long movieId);

        /**
         * 根据电影ID删除所有视频
         */
        int deleteByMovieId(@Param("movieId") Long movieId);

        /**
         * 批量删除视频
         */
        int deleteBatch(@Param("ids") List<Long> ids);

        /**
         * 统计电影的视频数量
         */
        int countByMovieId(@Param("movieId") Long movieId);

        /**
         * 查询指定分辨率的视频
         */
        List<Video> findByResolution(@Param("movieId") Long movieId,
                                     @Param("resolution") String resolution);

        /**
         * 查询最新上传的视频
         */
        List<Video> findLatest(@Param("limit") int limit);

        /**
         * 根据视频路径查询
         */
        Video findBySourceUrl(@Param("sourceUrl") String sourceUrl);

        /**
         * 更新视频播放状态
         */
        int updateStreamStatus(@Param("id") Long id, @Param("canStream") boolean canStream);

        /**
         * 批量更新播放状态
         */
        int batchUpdateStreamStatus(@Param("ids") List<Long> ids,
                                    @Param("canStream") boolean canStream);

        /**
         * 获取视频统计信息
         */
        Map<String, Object> findVideoStats(@Param("movieId") Long movieId);

        /**
         * 分页查询视频
         */
        List<Video> findByPage(@Param("movieId") Long movieId,
                               @Param("offset") int offset,
                               @Param("size") int size);

        /**
         * 根据条件搜索视频
         */
        List<Video> searchVideos(@Param("movieId") Long movieId,
                                 @Param("title") String title,
                                 @Param("resolution") String resolution,
                                 @Param("canStream") Boolean canStream);
    }

