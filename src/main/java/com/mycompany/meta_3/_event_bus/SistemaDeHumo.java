package com.mycompany.meta_3._event_bus;

public class SistemaDeHumo implements Subscriber {
    public void onEvent(Event event) {
        if (event instanceof BandaTocandoEvent) {
            BandaTocandoEvent e = (BandaTocandoEvent) event;
            if ("Through the Fire and Flames".equalsIgnoreCase(e.getNombreCancion())) {
                System.out.println("[SISTEMA DE HUMO] ¡Cancion epica detectada! Disparando efectos de humo en el escenario");
            }
        }
    }
}
