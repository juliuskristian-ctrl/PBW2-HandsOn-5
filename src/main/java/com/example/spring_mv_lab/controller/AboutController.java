package com.example.spring_mv_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping ( "/about")
    public  String about(Model model) {
        model.addAttribute("textHello", "Hello Julius From Model Attribute");
        return "about";
    }
}
