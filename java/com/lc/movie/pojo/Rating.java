package com.lc.movie.pojo;
import java.util.Date;
public class Rating {
    private Long id;
    private Long userId;
    private Long movieId;
    private Double score;
    private String likeLevel;
    private String comment;
    private Date createdAt;
    private Date updatedAt;
    // getters & setters

    public Rating() {
    }

    public Rating(Long id, Long userId, Long movieId, Double score, String likeLevel, String comment, Date createdAt, Date updatedAt) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.score = score;
        this.likeLevel = likeLevel;
        this.comment = comment;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getLikeLevel() {
        return likeLevel;
    }

    public void setLikeLevel(String likeLevel) {
        this.likeLevel = likeLevel;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
