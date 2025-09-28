package org.example.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect // Aspect 의 표식일뿐 컴포넌트는 아님 (Bean 으로 등록해줘야됨 )
//@Component
@Slf4j
public class AspectV1 {

    @Around("execution(* org.example.aop.order..*(..))")
    public Object doLog(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("[log_v1] {}", joinPoint.getSignature());
        return joinPoint.proceed();
    }
}
