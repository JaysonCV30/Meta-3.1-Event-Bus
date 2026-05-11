package com.mycompany.meta_3._event_bus;

public class PanelLED implements Subscriber {
    public void onEvent(Event event) {
        if(event instanceof BebidaServidaEvent) {
            BebidaServidaEvent e = (BebidaServidaEvent) event;
            System.out.println("[PANEL LED] Nueva bebida (" + e.getBebida() + ") servida en la " + e.getMesaId() + "!");
        } else if (event instanceof ComidaPreparadaEvent) {
            ComidaPreparadaEvent e = (ComidaPreparadaEvent) event;
            System.out.println("[PANEL LED] " + e.getPlato() + " lista para el Pedido " + e.getPedidoId() + "!");
        } else if (event instanceof BandaTocandoEvent) {
            BandaTocandoEvent e = (BandaTocandoEvent) event;
            System.out.println("[PANEL LED] Disfruten de '" + e.getNombreCancion() + "' tocada por " + e.getNombreBanda() + "!");
        }
    }
}
