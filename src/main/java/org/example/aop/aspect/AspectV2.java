package org.example.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
//@Component
public class AspectV2 {
    @Pointcut("execution(* org.example.aop.order..*(..))")
    public void allOrderProcess(){}

    @Around("allOrderProcess()")
    public Object doLog(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("[log_v2] {}", joinPoint.getSignature());
        return joinPoint.proceed();
    }
}
