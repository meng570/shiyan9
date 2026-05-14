package com.stu.helloserver.controller;

import com.stu.helloserver.common.Result;
import com.stu.helloserver.entity.User;
import com.stu.helloserver.mapper.UserMapper;
import com.stu.helloserver.security.JwtUtil;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Resource
    private UserMapper userMapper;

    @Resource
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @GetMapping("/test")
    public Result<String> test() {
        logger.info("Test endpoint called");
        return Result.success("Test successful");
    }

    @PostMapping("/test-post")
    public Result<String> testPost() {
        logger.info("Test POST endpoint called");
        return Result.success("POST Test successful");
    }

    @PostMapping
    public Result<String> register(@RequestBody User user) {
        User existingUser = userMapper.findByUsername(user.getUsername());
        if (existingUser != null) {
            return Result.error("用户名已存在");
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
        return Result.success("注册成功");
    }

    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        User existingUser = userMapper.findByUsername(user.getUsername());
        if (existingUser == null) {
            return Result.error("用户名不存在");
        }
        
        if (!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return Result.error("密码错误");
        }
        
        String token = jwtUtil.generateToken(existingUser.getUsername());
        return Result.success(token);
    }
}