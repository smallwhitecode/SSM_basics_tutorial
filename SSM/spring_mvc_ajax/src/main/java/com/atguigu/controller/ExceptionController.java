package com.atguigu.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * @Author:李强
 * @Date:2025/9/27
 * @Description:SSM
 */
@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(ArithmeticException.class)
    public String handleException(Exception ex, Model model) {
        model.addAttribute("ex", ex);
        return "error";
    }
}
