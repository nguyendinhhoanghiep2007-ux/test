package com.example.demo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HelloController{
    @GetMapping("hello")
    public String sayHello(){
        return "<h1> Project spring boot dau tien </h1>";
    }
    @GetMapping("Trang-chu")
    public String home(){
        return "home";
    }
}