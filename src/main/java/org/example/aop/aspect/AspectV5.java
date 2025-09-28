package org.example.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;


// focus on Aspect Order
@Configuration
public class AspectV5 {

//    @Bean
    public LogAspect logAspect(){
        return new LogAspect();
    }

//    @Bean
    public TransactionAspect transactionAspect(){
        return new TransactionAspect();
    }


    @Aspect
    @Slf4j
    @Order(2)
    public static class LogAspect{
        @Around("org.example.aop.pointcut.Pointcuts.allOrderProcess()")
        public Object doLogOrderProcess(ProceedingJoinPoint joinPoint) throws Throwable {
            log.info("[log_v5] {}", joinPoint.getSignature());
            return joinPoint.proceed();
        }
    }

    @Aspect
    @Slf4j
    @Order(1)
    public static class TransactionAspect{
        @Around("org.example.aop.pointcut.Pointcuts.allService()")
        public Object doTransactionService(ProceedingJoinPoint joinPoint) throws Throwable {
            try {
                log.info("start transaction");
                Object proceed = joinPoint.proceed();
                log.info("ent transaction");
                return proceed;
            }catch (Exception e){
                log.info("exception");
                throw e;
            }finally {
                log.info("release resource");
            }
        }
    }
}
