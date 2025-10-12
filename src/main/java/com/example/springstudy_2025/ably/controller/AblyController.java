package com.example.springstudy_2025.ably.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class AblyController {


    @GetMapping("/sale")
    public String sale(Model model){
    model.addAttribute("data", "에이블리는 365일 딱 하나만 사도 무료배송!");
        return "sale";
    }
}
