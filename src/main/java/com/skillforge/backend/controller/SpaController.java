package com.skillforge.backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SpaController {

    @RequestMapping({
        "/",
        "/login",
        "/register",
        "/dashboard",
        "/admin",
        "/admin/**",
        "/quizsetup",
        "/quiz",
        "/result",
        "/analytics/**",
        "/recommendations/**",
        "/progress/**"
    })
    public String index() {
        return "forward:/index.html";
    }
}
