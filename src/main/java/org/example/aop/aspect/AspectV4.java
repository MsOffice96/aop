package org.example.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
//@Component
public class AspectV4 {

    @Around("org.example.aop.pointcut.Pointcuts.allOrderProcess()")
    public Object doLog(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("[log_v4] {}", joinPoint.getSignature());
        return joinPoint.proceed();
    }

    @Around("org.example.aop.pointcut.Pointcuts.servicesInOrderProcess()")
    public Object doTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            log.info("transaction start");
            Object proceed = joinPoint.proceed();
            log.info("transaction end");
            return proceed;
        }catch (Exception e){
            log.info("rollback");
            throw e;
        }finally {
            log.info("release resource");
        }
    }
}
