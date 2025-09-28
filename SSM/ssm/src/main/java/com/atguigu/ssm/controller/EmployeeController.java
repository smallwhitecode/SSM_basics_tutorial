package com.atguigu.ssm.controller;

import com.atguigu.ssm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

/**
 * @Author:李强
 * @Date:2025/9/28
 * @Description:SSM
 */
@Controller
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
}
