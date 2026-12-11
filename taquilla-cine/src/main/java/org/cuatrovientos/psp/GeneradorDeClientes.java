package org.cuatrovientos.psp;

import java.util.Random;

public class GeneradorDeClientes implements Runnable{
    private ColaCine colaCine;
    private Random random = new Random();
    private long timestampInicio = 0;

    public GeneradorDeClientes (ColaCine colaCine){
        super();
        this.colaCine = colaCine;
    }

    @Override
	public void run() {
        
        timestampInicio = System.currentTimeMillis();

        try {

            int numEntradaCliente = 1;

            while (!colaCine.estaLlenoElCine() && System.currentTimeMillis()-timestampInicio < ConfiguracionDelCine.TIEMPO_TAQUILLA_ABIERTA) {
                
                int numClientesNuevos = random.nextInt(ConfiguracionDelCine.NUM_PERSONAS_MIN, ConfiguracionDelCine.NUM_PERSONAS_MAX + 1);
                    
                for (int i = 0; i < numClientesNuevos; i++) {

                    Cliente clienteNuevo = new Cliente("DNI-" + numEntradaCliente++);
                    colaCine.agregarClienteCola(clienteNuevo);
                }
                
                Thread.sleep(ConfiguracionDelCine.TIEMPO_PERSONAS_COLA);

            }

            
        } catch (Exception generalException) {
            Thread.currentThread().interrupt();
        }

    }
}
