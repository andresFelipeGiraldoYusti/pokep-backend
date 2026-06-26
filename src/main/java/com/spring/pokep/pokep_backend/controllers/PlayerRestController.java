package com.spring.pokep.pokep_backend.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class PlayerRestController {

    @GetMapping("/detalles_informacion")
    public Map<String, Object> getDetailsPlayer(){
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("name", "Red");
        respuesta.put("id", "1234567890");
        return respuesta;

    }

}

