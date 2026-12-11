package org.cuatrovientos.psp;

import java.util.Random;

public class Taquilla implements Runnable {
//coge un cliente, tarda 20-30 segundos en vender la entrada
//deja de vender cuando se llenan los 200 sitios o se terminan los 30 mins.

    private String nombreTaquilla;
    private ColaCine colaCine; //ANNE: recurso compartido entre Taquilla y GeneradorDeClientes
    private long timestampInicio = 0;
    private Random random = new Random(); //ANNE: num entre 20-30 para tiempo de venta entradas


    public Taquilla(String nombreTaquilla) {
		super();
		this.nombreTaquilla = nombreTaquilla;
	}

    @Override
	public void run() {

        timestampInicio = System.currentTimeMillis();

        try {

            while (!colaCine.estaLlenoElCine() && System.currentTimeMillis()-timestampInicio < ConfiguracionDelCine.TIEMPO_TAQUILLA_ABIERTA) {
                Cliente clienteNuevo = colaCine.recuperarSiguienteCliente();

                if (clienteNuevo != null){
                    Thread.sleep(random.nextInt(ConfiguracionDelCine.TIEMPO_VENTA_MIN, ConfiguracionDelCine.TIEMPO_VENTA_MAX +1));
                    System.out.println(nombreTaquilla + " vende entrada a " + clienteNuevo);
                }else{
                    Thread.sleep(ConfiguracionDelCine.ESPERA_TAQUILLA);
                }
            }
            
        } catch (Exception generalException) {
			Thread.currentThread().interrupt();
        }
    }

    public void asignarColaCine(ColaCine colaCine) {
		this.colaCine = colaCine;
	}




}
