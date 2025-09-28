package org.example.aop.pointcut;

import org.aspectj.lang.annotation.Pointcut;

public class Pointcuts {
    @Pointcut("execution(* org.example.aop.order..*(..))")
    public void allOrderProcess(){}

    @Pointcut("execution(* *..*Service.*(..))")
    public void allService(){}

    @Pointcut("allOrderProcess() && allService()")
    public void servicesInOrderProcess(){}
}
