package com.tienda.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class loginController {

    @GetMapping("/login")
    public String login() {
        return "login"; // busca templates/login.html
    }
}
