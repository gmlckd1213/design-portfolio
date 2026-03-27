package com.design.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/projects")
    public String projects() {
        return "projects";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/projects0")
    public String projects0() {
        return "projects0";
    }

    @GetMapping("/projects1")
    public String projects1() {
        return "projects1";
    }

    @GetMapping("/projects2")
    public String projects2() {
        return "projects2";
    }

    @GetMapping("/projects3")
    public String projects3() {
        return "projects3";
    }
}
