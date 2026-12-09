package com.pkj.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Around("@annotation(com.pkj.aop.annotation.Faccde)")
    public Object printInfo(ProceedingJoinPoint joinPoint) throws Throwable {
        //打印类名
        System.out.println(joinPoint.getTarget().getClass().getName());
        //打印方法名
        System.out.println(joinPoint.getSignature().getName());
        //打印参数
        for (Object arg : joinPoint.getArgs()) {
            System.out.println((String) arg);
        }
        //执行原始方法
        Object result = joinPoint.proceed();
        //返回值
        return  result;
    }
}
