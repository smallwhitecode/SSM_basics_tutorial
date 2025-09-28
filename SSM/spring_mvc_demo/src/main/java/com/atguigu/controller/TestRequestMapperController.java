package com.atguigu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * @Author:李强
 * @Date:2025/9/24
 * @Description:SSM
 */

@Controller
//@RequestMapping("/test")
public class TestRequestMapperController {

    @RequestMapping(
            value = {"/hello", "/abc"},
            method = {RequestMethod.GET, RequestMethod.POST}
    )
    public String hello() {
        return "success";
    }

    @RequestMapping("/test/rest/{id}/{username}")
    public String testRest(@PathVariable("id") Integer id, @PathVariable("username") String userName) {
        System.out.println("id:" + id + ",username:" + userName);
        return "success";
    }
}
