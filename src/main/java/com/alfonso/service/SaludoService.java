package com.alfonso.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // prueba también quitando esta línea para ver singleton
public class SaludoService {

    public String saludar(String nombre) {
        return "Hola " + nombre + " (Spring sin Boot)";
    }
}