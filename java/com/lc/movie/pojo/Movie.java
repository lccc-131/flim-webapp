package com.lc.movie.pojo;
import java.util.Date;
public class Movie {
    private Long id;
    private String title;
    private Integer year;
    private String director;
    private String summary;
    private String posterUrl;
    private Date createdAt;
    private Date updatedAt;
    private  String img;
    private  String type;
    // getters & setters


    public Movie() {
    }

    public Movie(String title, Long id, Integer year, String director, String summary, String posterUrl, Date updatedAt, Date createdAt) {
        this.title = title;
        this.id = id;
        this.year = year;
        this.director = director;
        this.summary = summary;
        this.posterUrl = posterUrl;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.img = img;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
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

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
