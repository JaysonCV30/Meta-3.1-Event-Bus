package com.mycompany.meta_3._event_bus;

import java.util.List;

public class SistemaDePedidos {
    private final EventBus bus;
    
    public SistemaDePedidos(EventBus bus) {
        this.bus = bus;
    }
    
    public void realizarPedido(String mesa, String pedidoId, List<String> items) {
        bus.publicar(new PedidoRealizadoEvent(mesa, pedidoId, items));
    }
}
