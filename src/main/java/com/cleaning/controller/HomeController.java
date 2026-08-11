package com.cleaning.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Our home cleaning service");
        model.addAttribute("content", "We offer reliable cleaning services you can trust.");
        return "home";
    }

    @GetMapping("/estimate")
    public String estimate(Model model) {
        model.addAttribute("title", "Request a cleaning quote");
        return "estimate";
    }
}
