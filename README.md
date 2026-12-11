# Simulación Taquilla de Cine (solo V1)
Proyecto de **Programación de Servicios y Procesos** que simula la venta presencial de entradas en un cine con múltiples taquillas concurrentes y una única cola compartida.

## Descripción (V1)

- El cine dispone de **200 asientos** y abre las taquillas **30 minutos** antes del inicio de la película.
- Hay **2 taquillas** funcionando en paralelo y **1 única cola infinita**.
- Llegan entre **10 y 15 clientes cada minuto** a la cola.
- Cada taquilla tarda entre **20 y 30 segundos** en vender una entrada.
- Al finalizar la simulación (cuando pasan los 30 minutos o se venden los 200 asientos), se muestra:
  - Cuántos clientes consiguieron entrada.
  - Cuántos clientes se quedaron sin entrada.
  - Cuánto tiempo duró la simulación.

> Todos los parámetros son configurables desde `ConfiguracionDelCine.java` (incluyendo `MS_CINE` para acelerar el tiempo durante las pruebas).

## Diseño de hilos y sincronización

- **Hilos e instancias:**
  - `Cine` (`main`): 1 instancia.
  - `GeneradorDeClientes`: 1 instancia.
  - `Taquilla`: `NUM_TAQUILLAS` instancias (2 por defecto).
- **Recurso compartido:** `ColaCine` (listas `clientesEsperando` y `clientesConEntrada`).
- **Condiciones de carrera:** dos taquillas podrían coger al mismo cliente o vender más de 200 entradas a la vez, o el generador podría modificar la cola mientras una taquilla lee. Se soluciona protegiendo `agregarClienteCola` y `recuperarSiguienteCliente` con un **`Semaphore(1)`**.
- **Bloqueos:** se evitan liberando siempre el semáforo (`release()`) dentro de un bloque `finally` en `recuperarSiguienteCliente`, garantizando que nunca quede retenido aunque la cola esté vacía o el cine lleno.
- **Inanición:** los clientes se atienden por orden de llegada (`getFirst()`), respetando el orden FIFO de la cola.
