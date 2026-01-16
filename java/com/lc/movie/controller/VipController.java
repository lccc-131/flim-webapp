package com.lc.movie.controller;
import com.lc.movie.pojo.User;
import com.lc.movie.pojo.VipTransaction;
import com.lc.movie.service.UserService;
import com.lc.movie.service.VipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.Calendar;
import java.util.Date;

@Controller
@RequestMapping("/vip")
public class VipController {

    @Autowired
    private VipService vipService;
    @Autowired
    private UserService userService;

    @GetMapping("/center")
    public String vipCenter(HttpSession session) {
        // 判断是否已登录
        User u = (User) session.getAttribute("currentUser");
        if (u == null) {
            return "redirect:/user/login"; // 未登录 跳到登录页
        }

        return "vip-center";  // 对应 /WEB-INF/jsp/vip_center.jsp
    }

    @PostMapping("/buy")
    @ResponseBody
    public String buyVip(@RequestParam Integer days, HttpSession session){
        User u = (User) session.getAttribute("currentUser");
        if (u==null) return "{\"status\":\"error\",\"msg\":\"请先登录\"}";
        // 生成交易（演示）
        VipTransaction tx = new VipTransaction();
        tx.setUserId(u.getId());
        tx.setAmount(days * 1.0); // 示例价格：1元/天
        tx.setDurationDays(days);
        Date now = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(now);
        cal.add(Calendar.DATE, days);
        tx.setStartTime(now);
        tx.setExpireTime(cal.getTime());
        tx.setStatus("SUCCESS"); // 演示：直接成功
        vipService.createTransaction(tx);

        // 更新用户vip_expire
        if (u.getVipExpire()==null || u.getVipExpire().before(now)){
            u.setVipExpire(tx.getExpireTime());
        } else {
            Calendar c2 = Calendar.getInstance();
            c2.setTime(u.getVipExpire());
            c2.add(Calendar.DATE, days);
            u.setVipExpire(c2.getTime());
        }
        u.setVip(true);
        userService.update(u);
        session.setAttribute("currentUser", userService.findById(u.getId()));
        return "{\"status\":\"ok\"}";
    }
}
