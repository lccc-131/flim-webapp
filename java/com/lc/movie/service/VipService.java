package com.lc.movie.service;
import com.lc.movie.pojo.VipTransaction;
public interface VipService {
    void createTransaction(VipTransaction tx);
    void markSuccess(Long txId);
}
