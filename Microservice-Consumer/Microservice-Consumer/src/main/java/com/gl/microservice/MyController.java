package com.gl.microservice;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class MyController {

    @Autowired
    private RestTemplate restTemplate;

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @PostMapping("/course/add")
    public String addCourse(@RequestParam String name, @RequestParam Double fee) {
        Course course = new Course(name, fee, null);
        restTemplate.postForEntity("http://Course-Micro-Service/course/add", course, Course.class);
        return "Course added";
    }
}
