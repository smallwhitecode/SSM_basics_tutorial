package com.atguigu.mybatis.mapper;

import com.atguigu.mybatis.pojo.Users;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Author:李强
 * @Date:2025/9/19
 * @Description:SSM
 */

public interface SelectMapper {

    /**
     * 根据id查询用户信息
     *
     * @param id
     * @return
     */
    Users getUserById(@Param("id") Integer id);

    /**
     * 查询所有用户信息
     *
     * @return
     */
    List<Users> getAllUsers();

    /**
     * 查询用户的总数量
     *
     * @return
     */
    Integer getCount();

    /**
     * 根据id查询用户信息为map集合
     *
     * @param id
     * @return
     */
    Map<String, Object> getUserByIdToMap(@Param("id") Integer id);

    /**
     * 查询所有的用户信息为map集合
     *
     * @return
     */
    //List<Map<String,Object>> getAllUserToMap();
    @MapKey("id")
    Map<String, Object> getAllUserToMap();
}
