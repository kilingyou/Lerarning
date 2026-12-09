package com.pkj.aop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TestAop {

    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = SpringApplication.run(TestAop.class, args)) {
            context.getBean(DemoService.class).sayHello("pkj");
        }
    }
}
