package com.stu.helloserver.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.entity.User;

public interface UserService {
    Result<Page<User>> getUserPage(Integer pageNum, Integer pageSize);
}