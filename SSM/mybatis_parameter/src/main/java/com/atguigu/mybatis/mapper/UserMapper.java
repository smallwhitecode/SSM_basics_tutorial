package com.atguigu.mybatis.mapper;

import com.atguigu.mybatis.pojo.Users;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * @Author:李强
 * @Date:2025/9/18
 * @Description:SSM
 */

public interface UserMapper {

    /**
     * 根据用户名查询用户信息
     * @param username
     * @return
     */
    Users getUserByUsername(String username);

    Users checkLogin(String username, String password);

    Users checkLoginByMap(Map<String, Object> map);

    void insertUsers(Users users);

    Users checkLoginByParam(@Param("username") String username, @Param("password") String password);


}
