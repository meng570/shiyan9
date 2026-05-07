package com.stu.helloserver.controller;

import com.stu.helloserver.common.Result;
import com.stu.helloserver.entity.User;
import com.stu.helloserver.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping
    public Result<String> register(@RequestBody User user) {
        return Result.success("注册成功");
    }

    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        return Result.success("登录成功");
    }
}