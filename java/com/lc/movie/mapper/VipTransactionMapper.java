package com.lc.movie.mapper;
import com.lc.movie.pojo.VipTransaction;
import java.util.Map;
public interface VipTransactionMapper {
    int insert(VipTransaction tx);
    int updateStatus(Map<String,Object> params);
    VipTransaction selectById(Long id);
}
