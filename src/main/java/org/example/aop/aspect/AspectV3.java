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
public class AspectV3 {

    @Pointcut("execution(* org.example.aop.order..*(..))")
    public void allOrderProcess(){}

    @Pointcut("execution(* *..*Service.*(..))")
    public void allService(){}

    @Around("allOrderProcess()")
    public Object doLog(ProceedingJoinPoint joinPoint) throws Throwable{
        log.info("[log_v3] {}", joinPoint.getSignature());
        return joinPoint.proceed();
    }

    @Around("allOrderProcess() && allService()")
    public Object doTransaction(ProceedingJoinPoint joinPoint) throws Throwable{
        try {
            log.info("start transaction");
            Object proceed = joinPoint.proceed();
            log.info("end transaction");
            return proceed;
        }catch (Exception e){
            log.info("rollback transaction");
            throw e;
        }finally {
            log.info("release resource");
        }
    }
}
