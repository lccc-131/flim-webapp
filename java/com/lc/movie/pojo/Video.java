package com.lc.movie.pojo;
import java.util.Date;
public class Video {
    private Long id;
    private Long movieId;
    private String sourceType;
    private String sourceUrl;
    private String resolution;
    private Integer durationSeconds;
    private String licenseInfo;
    private Boolean canStream;
    private Date createdAt;
    // getters & setters

    public Video() {
    }

    public Video(Long id, Long movieId, String sourceType, String sourceUrl, String resolution, Integer durationSeconds, String licenseInfo, Boolean canStream, Date createdAt) {
        this.id = id;
        this.movieId = movieId;
        this.sourceType = sourceType;
        this.sourceUrl = sourceUrl;
        this.resolution = resolution;
        this.durationSeconds = durationSeconds;
        this.licenseInfo = licenseInfo;
        this.canStream = canStream;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public String getLicenseInfo() {
        return licenseInfo;
    }

    public void setLicenseInfo(String licenseInfo) {
        this.licenseInfo = licenseInfo;
    }

    public Boolean getCanStream() {
        return canStream;
    }

    public void setCanStream(Boolean canStream) {
        this.canStream = canStream;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
