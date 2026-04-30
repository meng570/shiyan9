package com.stu.helloserver.entity;

import lombok.Data;

@Data
public class UserJoinInfoVO {
    private Long userId;
    private String username;
    private String realName;
    private String phone;
    private String address;
}