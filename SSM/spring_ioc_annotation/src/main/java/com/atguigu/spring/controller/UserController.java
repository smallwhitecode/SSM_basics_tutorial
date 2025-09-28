package com.atguigu.spring.controller;

import com.atguigu.spring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

/**
 * @Author:李强
 * @Date:2025/9/22
 * @Description:SSM
 */

//@Controller("controller")
@Controller
public class UserController {

    @Autowired
    private UserService userService;

    public void saveUser() {
        userService.saveUser();
    }
}
