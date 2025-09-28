package org.example.aop.member;

public class MemberServiceImpl implements MemberService{
    @Override
    public String hello(String param) {
        return "ok";
    }

    public String internal(String param){
        return "internal ok";
    }
}
