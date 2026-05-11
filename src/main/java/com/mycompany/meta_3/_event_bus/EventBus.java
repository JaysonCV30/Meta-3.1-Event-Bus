package com.mycompany.meta_3._event_bus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventBus {
    // Mapa que asocia un tipo de evento con la lista de suscriptores interesados
    private final Map<Class<? extends Event>, List<Subscriber>> subscribers = new HashMap<>();

    public void suscribir(Class<? extends Event> tipoDeEvento, Subscriber suscriptor) {
        subscribers.computeIfAbsent(tipoDeEvento, k -> new ArrayList<>()).add(suscriptor);
    }

    public void desuscribir(Class<? extends Event> tipoDeEvento, Subscriber suscriptor) {
        List<Subscriber> subs = subscribers.get(tipoDeEvento);
        if (subs != null) {
            subs.remove(suscriptor);
        }
    }

    public void publicar(Event evento) {
        List<Subscriber> subs = subscribers.get(evento.getClass());
        if (subs != null) {
            // Usamos una copia de la lista para evitar errores si alguien se suscribe/desuscribe durante la iteración
            for (Subscriber s : new ArrayList<>(subs)) {
                s.onEvent(evento);
            }
        }
    }
}
