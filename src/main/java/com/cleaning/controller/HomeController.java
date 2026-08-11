package com.cleaning.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "우리집 청소 서비스");
        model.addAttribute("content", "믿고 맡길 수 있는 청소 서비스를 제공합니다.");
        return "home";
    }

    @GetMapping("/estimate")
    public String estimate(Model model) {
        model.addAttribute("title", "청소 견적 요청");
        return "estimate";
    }
}
