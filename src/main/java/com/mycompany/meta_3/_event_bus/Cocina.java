package com.mycompany.meta_3._event_bus;

public class Cocina implements Subscriber {
    private final EventBus bus;
    
    public Cocina(EventBus bus) {
        this.bus = bus;
    }
    
    public void onEvent(Event event) {
        if (event instanceof PedidoRealizadoEvent) {
            PedidoRealizadoEvent pedido = (PedidoRealizadoEvent) event;
            for (String item : pedido.getItems()) {
                if (item.toLowerCase().contains("hamburguesa") || item.toLowerCase().contains("comida")) {
                    //Simulamos el tiempo
                    new Thread(() -> {
                        try {
                            Thread.sleep(5000);
                            bus.publicar(new ComidaPreparadaEvent(pedido.getPedidoId(), item));
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }).start();
                }
            }
        }
    }
}
