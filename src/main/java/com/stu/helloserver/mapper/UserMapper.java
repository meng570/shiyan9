package com.stu.helloserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.stu.helloserver.entity.User;
import com.stu.helloserver.entity.UserJoinInfoVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    IPage<UserJoinInfoVO> selectUserAndInfoPage(Page<UserJoinInfoVO> page, @Param(Constants.WRAPPER) com.baomidou.mybatisplus.core.conditions.Wrapper<User> wrapper);
}