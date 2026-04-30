package com.stu.helloserver.service;

import com.stu.helloserver.common.Result;
import com.stu.helloserver.entity.UserJoinInfoVO;

public interface UserService {
    Result<UserJoinInfoVO> getUserJoinInfo(Long userId);
    Result<String> updateUserInfo(Long userId, String realName, String phone, String address);
}