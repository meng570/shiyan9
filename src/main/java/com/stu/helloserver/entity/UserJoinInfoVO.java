package com.stu.helloserver.entity;

import lombok.Data;

@Data
public class UserJoinInfoVO {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private String realName;
    private String phone;
    private String address;
}