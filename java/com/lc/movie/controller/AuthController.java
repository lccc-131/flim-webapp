package com.lc.movie.controller;
import com.lc.movie.pojo.User;
import com.lc.movie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage(){ return "login"; }

    @GetMapping("/register")
    public String registerPage(){ return "register"; }

    @PostMapping("/register")
    public String doRegister(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam(required=false) String email,
                             Model model){
        if(userService.findByUsername(username)!=null){
            model.addAttribute("error","用户名已存在");
            return "register";
        }
        User u = new User();
        u.setUsername(username);
        u.setEmail(email);
        userService.register(u, password);
        return "redirect:/auth/login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model){
        User u = userService.findByUsername(username);
        if(u==null || !userService.checkPassword(u,password)){
            model.addAttribute("error","用户名或密码错误");
            return "login";
        }
        session.setAttribute("currentUser", u);
        return "redirect:/movies";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }
}
