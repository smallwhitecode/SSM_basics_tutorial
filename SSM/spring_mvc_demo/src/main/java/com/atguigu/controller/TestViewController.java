package com.atguigu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Author:李强
 * @Date:2025/9/26
 * @Description:SSM
 */

@Controller
public class TestViewController {

    @RequestMapping("/testHello")
    public String testHello(){
        return "success";
    }

    @RequestMapping("//test/forward")
    public String testForward(){
        return "forward:/testHello";
    }

    @RequestMapping("/test/redirect")
    public String testRedirect(){
        return "redirect:/testHello";
    }
}
