package com.atguigu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Author:李强
 * @Date:2025/9/24
 * @Description:SSM
 */

@Controller
public class HelloController {

    @RequestMapping("/")
    public String portal() {
        return "index";
    }

    @RequestMapping("/hello")
    public String hello() {
        return "success";
    }
}
