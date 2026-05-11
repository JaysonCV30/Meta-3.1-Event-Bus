package com.mycompany.meta_3._event_bus;

public class Barra implements Subscriber {
    private final EventBus bus;
    
    public Barra(EventBus bus){
        this.bus = bus;
    }
    
    public void onEvent(Event event) {
        if (event instanceof PedidoRealizadoEvent) {
            PedidoRealizadoEvent pedido = (PedidoRealizadoEvent) event;
            for (String item : pedido.getItems()) {
                if (item.toLowerCase().contains("cerveza") || item.toLowerCase().contains("bebida")) {
                    // Simulamos el tiempo
                    new Thread(() -> {
                        try {
                            Thread.sleep(2000);
                            bus.publicar(new BebidaServidaEvent(pedido.getMesaId(), item));
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }).start();
                }
            }
        }
    }
}
