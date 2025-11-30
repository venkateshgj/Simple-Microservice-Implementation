package com.microservic.serviceA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@RestController
@RequestMapping("/service-a")
public class HelloController {

    @Autowired
    private RestTemplate restTemplate;
    @GetMapping("/hello")
    public String hello() {
        System.out.println("----------Service A endpoint Triggered----------");
        return "Hello from Service A";
    }


    @GetMapping("/call-service-b")
    public String callB() {
        return restTemplate.getForObject("http://SERVICE-B//service-b//hello", String.class);
    }
}