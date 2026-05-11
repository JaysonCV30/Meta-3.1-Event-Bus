package com.mycompany.meta_3._event_bus;

import java.util.Arrays;

public class Meta_31_Event_Bus {

    public static void main(String[] args) {
        EventBus bus = new EventBus();
        
        SistemaDePedidos sistemaPedidos = new SistemaDePedidos(bus);
        Barra barra = new Barra(bus);
        Cocina cocina = new Cocina(bus);
        Banda banda = new Banda(bus);
        SistemaDeSonido sistemaSonido = new SistemaDeSonido();
        PanelLED panelLED = new PanelLED();
        
        //Bonus: componente agregado sin modificar lo demas
        SistemaDeHumo sistemaHumo = new SistemaDeHumo();
        
        bus.suscribir(PedidoRealizadoEvent.class, barra);
        bus.suscribir(PedidoRealizadoEvent.class, cocina);
        bus.suscribir(BandaTocandoEvent.class, sistemaSonido);
        bus.suscribir(BebidaServidaEvent.class, panelLED);
        bus.suscribir(ComidaPreparadaEvent.class, panelLED);
        bus.suscribir(BandaTocandoEvent.class,sistemaHumo);
        bus.suscribir(BandaTocandoEvent.class, panelLED);
        
        System.out.println("=== BIENVENIDOS A LA TABERNA EL GOLEM ALQUIMICO ===");
        
        // Iniciar prueba
        sistemaPedidos.realizarPedido("Mesa 5", "123", Arrays.asList("1 Cerveza", "1 Hamburguesa"));
    
        // La banda toca una cancion
        banda.tocarCancion("Los Seguidores de Dijkstra", "El Algoritmo del Amor", 180);
        
        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n--- Mas tarde en la noche ---");
        
        banda.tocarCancion("DragonForce", "Through the Fire and Flames", 442);
    }
}
