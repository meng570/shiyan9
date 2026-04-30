package com.stu.helloserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stu.helloserver.entity.UserInfo;
import com.stu.helloserver.entity.UserJoinInfoVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {

    @Select("""
            SELECT
                u.id AS userId,
                u.username,
                i.real_name AS realName,
                i.phone,
                i.address
            FROM sys_user u
            LEFT JOIN user_info i ON u.id = i.user_id
            WHERE u.id = #{userId}
            """)
    UserJoinInfoVO selectUserJoinInfo(@Param("userId") Long userId);

    @Update("UPDATE user_info SET real_name=#{realName},phone=#{phone},address=#{address} WHERE user_id=#{userId}")
    int updateUserInfo(
            @Param("userId") Long userId,
            @Param("realName") String realName,
            @Param("phone") String phone,
            @Param("address") String address
    );
}