package com.lc.movie.pojo;
import java.util.Date;
public class User {
    private Long id;
    private String username;
    private String email;
    private String passwordHash;
    private Boolean isVip;
    private Date vipExpire;
    private Date createdAt;
    private Date updatedAt;


    public User() {
    }

    public User(String username, Long id, String email, Boolean isVip, String passwordHash, Date vipExpire, Date createdAt, Date updatedAt) {
        this.username = username;
        this.id = id;
        this.email = email;
        this.isVip = isVip;
        this.passwordHash = passwordHash;
        this.vipExpire = vipExpire;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Boolean getVip() {
        return isVip;
    }

    public void setVip(Boolean vip) {
        isVip = vip;
    }

    public Date getVipExpire() {
        return vipExpire;
    }

    public void setVipExpire(Date vipExpire) {
        this.vipExpire = vipExpire;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}
