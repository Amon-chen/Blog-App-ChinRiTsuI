package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BlogController {

    @GetMapping("/blog/list")
    public String showList() {

        return "blog-list";
    }

    @GetMapping("/blog/register")
    public String showRegister() {

        return "blog-register";
    }

    @GetMapping("/blog/edit")
    public String showEdit() {

        return "blog-edit";
    }
}