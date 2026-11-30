package com.planificador.taskplannerapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    // GET / -> responde que la API esta encendida.
    // SnapDeploy revisa esta ruta para saber si el contenedor ya arranco.
    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("status", "ok", "api", "/api/tasks");
    }
}
