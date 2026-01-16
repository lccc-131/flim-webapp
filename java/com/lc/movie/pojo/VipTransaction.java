package com.lc.movie.pojo;
import java.util.Date;
public class VipTransaction {
    private Long id;
    private Long userId;
    private Double amount;
    private Integer durationDays;
    private Date startTime;
    private Date expireTime;
    private String transactionId;
    private String status;
    private Date createdAt;
    // getters & setters

    public VipTransaction() {
    }

    public VipTransaction(Long id, Long userId, Double amount, Integer durationDays, Date startTime, Date expireTime, String transactionId, String status, Date createdAt) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.durationDays = durationDays;
        this.startTime = startTime;
        this.expireTime = expireTime;
        this.transactionId = transactionId;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(Date expireTime) {
        this.expireTime = expireTime;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
