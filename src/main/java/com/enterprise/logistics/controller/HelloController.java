package com.enterprise.logistics.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {
    
    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    @ResponseBody
    public String hello() {
        return "Hello World - Logistics Enterprise Application";
    }
    
    @RequestMapping(value = "/suca", method = RequestMethod.GET)
    public ModelAndView home() {
        ModelAndView modelAndView = new ModelAndView("home");
        modelAndView.addObject("message", "Benvenuto nell'applicazione Logistics Enterprise");
        modelAndView.addObject("version", "1.0.0");
        return modelAndView;
    }
    
    @RequestMapping(value = "/status", method = RequestMethod.GET)
    @ResponseBody
    public String status() {
        return "{\"status\":\"OK\",\"application\":\"Logistics Enterprise Application\",\"version\":\"1.0.0\"}";
    }
}