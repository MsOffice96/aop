package org.example.aop.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.context.annotation.Configuration;

// focus on Advice (@Around, @Before, @AfterReturning, @AfterException, @After)
@Aspect
@Configuration // (Included @Component)
@Slf4j
public class AspectV6 {

    @Around("org.example.aop.pointcut.Pointcuts.servicesInOrderProcess()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            // @Before
            log.info("[@Around] transaction start");
            Object proceed = joinPoint.proceed();
            // @AfterReturning
            log.info("[@Around] transaction end");
            return proceed;
        }catch (Exception e){
            // @AfterThrowing
            log.info("[@Around] exception rollback");
            throw e;
        }finally {
            // @After
            log.info("[@Around] release resource");
        }
    }

    @Before("org.example.aop.pointcut.Pointcuts.servicesInOrderProcess()")
    public void before(JoinPoint joinPoint){
        log.info("[@Before] {}", joinPoint.getSignature());
    }

    @AfterReturning(
            value = "org.example.aop.pointcut.Pointcuts.servicesInOrderProcess()",
            returning = "returnObject"
    )
    public void afterReturning(JoinPoint joinPoint, Object returnObject){
        log.info("[@AfterReturning] {}, return={}", joinPoint.getSignature(), returnObject);
    }

    @AfterThrowing(
            value = "org.example.aop.pointcut.Pointcuts.servicesInOrderProcess()",
            throwing = "e"
    )
    public void afterThrowing(JoinPoint joinPoint, Exception e){
        log.info("[@AfterThrowing] {}, exception={}", joinPoint.getSignature(), e.getMessage());
    }

    @After(value = "org.example.aop.pointcut.Pointcuts.servicesInOrderProcess()")
    public void after(JoinPoint joinPoint){
        log.info("[@After] {}",joinPoint.getSignature());
    }

}
