package com.devexpo.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WebController {

    @RequestMapping(value = {
            "/",
            "/login",
            "/jobseekerDashboard",
            "/RecruiterDashboard",
            "/saved-jobs",
            "/profile",
            "/applied-jobs"
    })

    public String forward() {

        return "forward:/index.html";
    }
}