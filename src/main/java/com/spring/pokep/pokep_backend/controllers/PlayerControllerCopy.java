package com.spring.pokep.pokep_backend.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class PlayerControllerCopy {

    @GetMapping("/detalles_info")
    public String info(){
        
        return "detalles_info";

    }

}

