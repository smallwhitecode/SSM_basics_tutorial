package com.atguigu.spring.proxy.annotation;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Author:李强
 * @Date:2025/9/23
 * @Description:SSM
 */

@Component
@Aspect
@Order(1)
public class ValidateAspect {

    //@Before("execution(* com.atguigu.spring.proxy.annotation.CalculatorImpl.*(..))")
    @Before("com.atguigu.spring.proxy.annotation.LoggerAspect.pointCut()")
    public void beforeMethod() {
        System.out.println("ValidateAspect-->前置通知");
    }
}
