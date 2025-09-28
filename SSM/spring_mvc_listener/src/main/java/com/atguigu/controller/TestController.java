package com.atguigu.controller;

import com.atguigu.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

/**
 * @Author:李强
 * @Date:2025/9/28
 * @Description:SSM
 */
@Controller
public class TestController {

    @Autowired
    private HelloService helloService;
}
