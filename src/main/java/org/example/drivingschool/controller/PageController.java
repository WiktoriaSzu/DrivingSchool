package org.example.drivingschool.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/instructors")
    public String instructorsPage() {
        return "forward:/instructors.html";
    }
}
