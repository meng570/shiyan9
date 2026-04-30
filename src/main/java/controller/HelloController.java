package com.stu.helloserver.controller;

import com.stu.helloserver.common.Result;
import com.stu.helloserver.entity.UserJoinInfoVO;
import com.stu.helloserver.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @Resource
    private UserService userService;

    @GetMapping("/user/{id}")
    public Result<UserJoinInfoVO> getUser(@PathVariable Long id) {
        return userService.getUserJoinInfo(id);
    }

    @PutMapping("/user/{id}")
    public Result<String> updateUser(
            @PathVariable Long id,
            @RequestParam String realName,
            @RequestParam String phone,
            @RequestParam String address
    ) {
        return userService.updateUserInfo(id, realName, phone, address);
    }
}