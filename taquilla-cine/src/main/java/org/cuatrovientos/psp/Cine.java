package org.cuatrovientos.psp;

import java.util.ArrayList;
import java.util.List;

public class Cine 
{
    public static void main( String[] args ) throws InterruptedException
    {
    //crea las taquillas, la cola y el generadorDeCliente
    //arranca los hilos: taquilla
    //espera a que terminen
    //resultado
        ColaCine colaCine = new ColaCine();
        GeneradorDeClientes generadorDeClientes = new GeneradorDeClientes(colaCine);

        Thread hiloGeneradorClientes = new Thread(generadorDeClientes);
        hiloGeneradorClientes.start();

        List<Thread> hilosTaquillas = new ArrayList<>();

        long inicio = System.currentTimeMillis();

        for (int i = 0; i < ConfiguracionDelCine.NUM_TAQUILLAS; i++){
            Taquilla taquilla = new Taquilla("Taquilla " + (i + 1));
            taquilla.asignarColaCine(colaCine);
            Thread hiloTaquilla = new Thread(taquilla);
            hiloTaquilla.start();
            hilosTaquillas.add(hiloTaquilla);
        }

        hiloGeneradorClientes.join();

        for (Thread thread : hilosTaquillas) {
            thread.join();
        }

        long duracion = System.currentTimeMillis() - inicio;
        System.out.println(colaCine.toString() + "; duracion: " + duracion);

    }
}
