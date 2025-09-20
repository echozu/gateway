package com.muse.gateway.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NacosController {

    @Value("${server.port}")
    private int port;


    @GetMapping("/sayHello")
    public String sayHello() {
        System.out.println("[gateway-nacos-provider]: sayHello");
        return "[gateway-nacos-provider]: sayHello port=" + port;
    }
}
