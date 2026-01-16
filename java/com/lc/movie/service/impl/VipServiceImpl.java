package com.lc.movie.service.impl;
import com.lc.movie.mapper.VipTransactionMapper;
import com.lc.movie.mapper.UserMapper;
import com.lc.movie.pojo.VipTransaction;
import com.lc.movie.pojo.User;
import com.lc.movie.service.VipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Calendar;

@Service
public class VipServiceImpl implements VipService {

    @Autowired
    private VipTransactionMapper txMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional
    public void createTransaction(VipTransaction tx) {
        txMapper.insert(tx);
    }

    @Override
    @Transactional
    public void markSuccess(Long txId) {
        VipTransaction tx = txMapper.selectById(txId);
        if(tx == null) return;
        Map<String,Object> params = new HashMap<>();
        params.put("id", txId);
        params.put("status", "SUCCESS");
        txMapper.updateStatus(params);

        // update user vip expire
        User u = userMapper.selectById(tx.getUserId());
        Date now = new Date();
        if (u != null) {
            Date newExpire;
            if (u.getVipExpire() == null || u.getVipExpire().before(now)) {
                newExpire = tx.getExpireTime();
            } else {
                Calendar cal = Calendar.getInstance();
                cal.setTime(u.getVipExpire());
                cal.add(Calendar.DATE, tx.getDurationDays());
                newExpire = cal.getTime();
            }
            u.setVipExpire(newExpire);
            u.setVip(true);
            userMapper.update(u);
        }
    }
}
