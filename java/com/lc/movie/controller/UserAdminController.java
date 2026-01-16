package com.lc.movie.controller;

import com.lc.movie.pojo.User;
import com.lc.movie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/admin/user")
public class UserAdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String list(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "/admin/user-list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "/admin/user-edit";
    }

    @PostMapping("/update")
    public String update(
            @RequestParam("id") Long id,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam(value = "vip", required = false) String vipStr,
            @RequestParam(value = "vipExpire", required = false) String vipExpireStr) {

        // 获取现有用户（保留密码等字段）
        User existingUser = userService.findById(id);

        // 更新可修改的字段
        existingUser.setUsername(username);
        existingUser.setEmail(email);

        // 处理VIP状态（复选框特殊处理）
        if ("true".equals(vipStr)) {
            existingUser.setVip(true);
        } else {
            existingUser.setVip(false);
        }

        // 处理VIP过期日期
        if (vipExpireStr != null && !vipExpireStr.trim().isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date vipExpire = sdf.parse(vipExpireStr);
                existingUser.setVipExpire(vipExpire);
            } catch (ParseException e) {
                // 解析失败，设为null
                existingUser.setVipExpire(null);
            }
        } else {
            existingUser.setVipExpire(null);
        }

        // 更新修改时间
        existingUser.setUpdatedAt(new Date());

        // 保存更新
        userService.update(existingUser);
        return "redirect:/admin/user/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable long id) {
        userService.delete(id);
        return "redirect:/admin/user/list";
    }
}