package com.sample.cartify.controller;

import com.sample.cartify.dto.LoginRequestDto;
import com.sample.cartify.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDto lgr) {

        System.out.println("LOGIN API HIT");

        return authService.login(lgr);
    }
}