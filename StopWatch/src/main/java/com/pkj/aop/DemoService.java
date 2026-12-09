package com.pkj.aop;

import com.pkj.aop.annotation.Faccde;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    @Faccde
    public void sayHello(String name) {
        System.out.println("hello"+name);
    }
}
