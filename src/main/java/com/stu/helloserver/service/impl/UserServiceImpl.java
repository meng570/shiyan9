package com.stu.helloserver.service.impl;

import cn.hutool.json.JSONUtil;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.entity.UserJoinInfoVO;
import com.stu.helloserver.mapper.UserInfoMapper;
import com.stu.helloserver.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserInfoMapper userInfoMapper;

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private static final String KEY = "user:info:";

    @Override
    public Result<UserJoinInfoVO> getUserJoinInfo(Long userId) {
        String json = stringRedisTemplate.opsForValue().get(KEY + userId);
        if (json != null) {
            return Result.success(JSONUtil.toBean(json, UserJoinInfoVO.class));
        }

        UserJoinInfoVO vo = userInfoMapper.selectUserJoinInfo(userId);
        if (vo == null) {
            return Result.error("用户不存在");
        }

        stringRedisTemplate.opsForValue().set(KEY + userId, JSONUtil.toJsonStr(vo), 10, TimeUnit.MINUTES);
        return Result.success(vo);
    }

    @Override
    public Result<String> updateUserInfo(Long userId, String realName, String phone, String address) {
        int rows = userInfoMapper.updateUserInfo(userId, realName, phone, address);
        if (rows == 0) {
            return Result.error("更新失败");
        }
        stringRedisTemplate.delete(KEY + userId);
        return Result.success("更新成功");
    }
}