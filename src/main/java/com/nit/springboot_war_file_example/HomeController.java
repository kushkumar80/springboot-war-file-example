package com.nit.springboot_war_file_example;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/test")

    public String test(){
        return "This is the testing of deployment";
    }
    @RequestMapping("/test1")
    public String test1(){
        return "This is the testing ";
    }
}
