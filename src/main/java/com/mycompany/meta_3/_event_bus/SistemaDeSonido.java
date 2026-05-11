package com.mycompany.meta_3._event_bus;

public class SistemaDeSonido implements Subscriber {
    public void onEvent(Event event) {
        if (event instanceof BandaTocandoEvent) {
            BandaTocandoEvent e = (BandaTocandoEvent) event;
            System.out.println("[SISTEMA SONIDO] Ajustando ecualizador para: " + e.getNombreCancion());
        }
    }
}
