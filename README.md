# Meta_3.1_Analisis
# La Taberna del Gólem Alquímico - Event Bus

Este proyecto implementa el patrón arquitectónico "Publisher/Subscriber" utilizando un **Event Bus** en Java, diseñado para gestionar de forma asíncrona y desacoplada los eventos de una taberna.

## Cómo ejecutar el proyecto
1. Clona este repositorio.
2. Abre el proyecto en un IDE compatible con Java (como Apache NetBeans, IntelliJ o Eclipse).
3. Busca la clase `Main.java` y ejecuta el archivo.
4. Podrás observar en la consola cómo los eventos se publican y los suscriptores reaccionan asíncronamente (simulando tiempos de preparación de 2 y 5 segundos).

## Arquitectura
* **EventBus**: Actúa como el intermediario central que enruta los eventos.
* **Publishers**: `SistemaDePedidos`, `Banda`, `Cocina` (al terminar), `Barra` (al terminar).
* **Subscribers**: `Barra`, `Cocina`, `SistemaDeSonido`, `PanelLED`, `SistemaDeHumo`.

## ✨ BONUS Implementado
Se ha demostrado la extensibilidad del sistema agregando un nuevo suscriptor llamado `SistemaDeHumo`. Este componente escucha el `BandaTocandoEvent` y reacciona únicamente cuando suena la canción "Through the Fire and Flames", **sin necesidad de modificar el código existente** de la clase `Banda` ni del `EventBus`.
