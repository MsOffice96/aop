package org.example.aop;

import lombok.extern.slf4j.Slf4j;
import org.example.aop.order.OrderRepository;
import org.example.aop.order.OrderService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Slf4j
public class AopTest {
    @Autowired
    OrderService orderService;
    @Autowired
    OrderRepository orderRepository;

    @Test
    void aopInfo() throws Exception{
        // given
        log.info("{}", AopUtils.isAopProxy(orderService));
        log.info("{}", AopUtils.isAopProxy(orderRepository));
        // when

        // then
    }

    @Test
    void success() throws Exception{
        // given
        orderService.orderItem("itemA");
        // when

        // then
    }

    @Test
    @DisplayName(value = "exception case")
    void exception() throws Exception{
        // given
        assertThatThrownBy(()->orderService.orderItem("ex"))
                .isInstanceOf(IllegalStateException.class);
        // when

        // then
    }
}
