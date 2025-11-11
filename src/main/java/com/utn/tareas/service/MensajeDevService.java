package com.utn.tareas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Autowired
    private TareaService tareaService;

    @Override
    public void mostrarBienvenida() {
        System.out.println("Hola dev! sigamos desarrollando el proyecto... primero vamos a recordar algunas cosas:");
        tareaService.imprimirConfiguracion();
        System.out.println("======================================INICIO======================================");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Hemos terminado! nos vemos en la próxima ejecución");
        System.out.println("======================================FIN======================================");
    }
}
