package com.mycompany.meta_3._event_bus;

public class Banda {
    private final EventBus bus;
    
    public Banda(EventBus bus) {
        this.bus = bus;
    }
    
    public void tocarCancion(String banda, String cancion, int duracion) {
        bus.publicar(new BandaTocandoEvent(banda, cancion, duracion));
    }
}
