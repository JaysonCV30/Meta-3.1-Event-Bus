package com.mycompany.meta_3._event_bus;

import java.util.List;

public class PedidoRealizadoEvent implements Event {
    private final String mesaId;
    private final String pedidoId;
    private final List<String> items;
    
    public PedidoRealizadoEvent(String mesaId, String pedidoId, List<String> items) {
        this.mesaId = mesaId;
        this.pedidoId = pedidoId;
        this.items = items;
    }

    public String getMesaId() { 
        return mesaId; 
    }
    
    public String getPedidoId() { 
        return pedidoId; 
    }
    
    public List<String> getItems() { 
        return items; 
    }
}
