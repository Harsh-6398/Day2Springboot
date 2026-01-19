package com.example.day2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
//@ResponseBody
public class Home {
    @GetMapping("/")
    public String hello(){
        return "index";
    }
    @GetMapping("/about.html")
    public String about(){
        return "about";
    }
    @GetMapping("/home.html")
    public String home(){
        return "home";
    }

}
