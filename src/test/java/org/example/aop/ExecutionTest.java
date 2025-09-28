package org.example.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.example.aop.member.MemberServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;

import java.beans.Transient;
import java.lang.reflect.Method;

import static org.assertj.core.api.Assertions.*;

@Slf4j
public class ExecutionTest {
    AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
    Method helloMethod;

    @BeforeEach
    public void init() throws NoSuchMethodException {
        helloMethod = MemberServiceImpl.class.getMethod("hello", String.class);
    }

    @Test
    void printMethod(){
        log.info("{}", helloMethod);
    }

    @Test
    void exactMatch(){
        pointcut.setExpression("execution(public String org.example.aop.member.MemberServiceImpl.hello(String))");
        assertThat(pointcut.matches(helloMethod, MemberServiceImpl.class)).isTrue();
    }

    @Test
    void allMatch(){
        /*
        접근제어자(생략 가능?)
        반환 타입
        선언 타입(생략 가능?)
        메소드 이름
        파라미터
        예외(생략 가능?)
        -> 접근제어자 반환타입 선언타입.메소드이름.(파라메터) 예외
         */
        pointcut.setExpression("execution(* *(..))");
        assertThat(pointcut.matches(helloMethod, MemberServiceImpl.class)).isTrue();

    }

    @Test
    void nameMatcher(){
        pointcut.setExpression("execution(* *llo(..))");
        assertThat(pointcut.matches(helloMethod,MemberServiceImpl.class)).isTrue();
    }

    @Test
    void packageExactMath1(){
        // execution(public String org.example.aop.member.MemberServiceImpl.hello(String))
        pointcut.setExpression("execution(* )");
    }

}
