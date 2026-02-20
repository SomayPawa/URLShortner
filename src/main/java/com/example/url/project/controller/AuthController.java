package com.example.url.project.controller;

import com.example.url.project.config.SecurityConfig;
import com.example.url.project.dto.RegisterRequest;
import com.example.url.project.repository.UrlRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {
    private final UrlRepository urlRepository;
    private final SecurityConfig securityConfig;

    public AuthController(UrlRepository urlRepository , SecurityConfig securityConfig){
        this.urlRepository = urlRepository;
        this.securityConfig = securityConfig;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request){

    }
}
