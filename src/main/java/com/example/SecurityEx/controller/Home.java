package com.example.SecurityEx.controller;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpRequest;

@RestController
public class Home {

    @GetMapping
    public String home(HttpServletRequest request){
        return "Hello greet" + request.getSession().getId();
    }
}
