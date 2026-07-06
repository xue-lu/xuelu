package com.glht.smartshop.controller;

import com.glht.smartshop.entity.User;
import com.glht.smartshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           Model model) {
        if (userMapper.findByUsername(username) != null) {
            model.addAttribute("error", "用户名已存在");
            return "register";
        }
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "两次密码不一致");
            return "register";
        }
        if (password.length() < 6) {
            model.addAttribute("error", "密码至少6位");
            return "register";
        }
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword("{noop}" + password);
        newUser.setActive(1);
        userMapper.insertUser(newUser);
        userMapper.assignRole(newUser.getId(), 2);
        model.addAttribute("message", "注册成功！请登录");
        return "login";
    }

    @GetMapping("/change-password")
    public String changePasswordPage() {
        return "change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userMapper.findByUsername(username);
        if (user == null) {
            model.addAttribute("error", "用户不存在");
            return "change-password";
        }
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            model.addAttribute("error", "原密码错误");
            return "change-password";
        }
        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "两次输入的新密码不一致");
            return "change-password";
        }
        if (newPassword.length() < 6) {
            model.addAttribute("error", "新密码至少6位");
            return "change-password";
        }
        userMapper.updatePassword(username, "{noop}" + newPassword);
        SecurityContextHolder.clearContext();
        model.addAttribute("message", "密码修改成功，请重新登录");
        return "login";
    }
}