package com.atguigu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Author:李强
 * @Date:2025/9/27
 * @Description:SSM
 */
@Controller
public class TestController {

    @RequestMapping("/test/hello")
    public String testHello() {
        return "success";
    }
}
