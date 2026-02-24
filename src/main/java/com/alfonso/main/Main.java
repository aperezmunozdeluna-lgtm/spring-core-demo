package com.alfonso.main;

import com.alfonso.config.AppConfig;
import com.alfonso.service.SaludoService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        // 1) Arrancamos el contenedor Spring
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // 2) Pedimos el bean y lo usamos
        SaludoService saludoService = context.getBean(SaludoService.class);
        System.out.println(saludoService.saludar("Alfonso"));

        // 3) Probar scope (prototype vs singleton)
        SaludoService s1 = context.getBean(SaludoService.class);
        SaludoService s2 = context.getBean(SaludoService.class);
        System.out.println("¿Misma instancia? " + (s1 == s2));

        // 4) Cerramos al final SIEMPRE
        context.close();
    }
}