package com.example.mycoolapp.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class FunRestController {

    // inject custom properties
    @Value("${developer.name}")
    private String developerName;
    @Value("${team.name}")
    private String teamName;

    // expose "/" return "Hello World"
    @GetMapping("/")
    public String sayHello(){
        return "Hello World New!";
    }

    @GetMapping("/post")
    public String showPosts(){
        return "New Post";
    }

    @GetMapping("/about")
    public Map<String, String> showAbout() {
        Map<String, String> mp = new HashMap<>();
        mp.put("developer", developerName);
        mp.put("team", teamName);
        return mp;
    }
    
}
