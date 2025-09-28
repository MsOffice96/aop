package org.example.aop.order;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class OrderRepository {
    public String save(String itemId){
        log.info(this.getClass().getSimpleName());
        if ("ex".equals(itemId)){
            throw new IllegalStateException("예외 발생!");
        }
        return "ok";
    }
}

