package org.cuatrovientos.psp;

public class ConfiguracionDelCine {
    private static final int MS_CINE = 10; //para ir más rapido en la demo

    public static final int NUM_TAQUILLAS = 2;

    public static final int NUM_ASIENTOS = 200;

    public static final int TIEMPO_TAQUILLA_ABIERTA = 30*60*MS_CINE;

    public static final int ESPERA_TAQUILLA = 50;

    public static final int TIEMPO_VENTA_MIN = 20*MS_CINE;
    public static final int TIEMPO_VENTA_MAX = 30*MS_CINE;

    public static final int NUM_PERSONAS_MIN = 10;
    public static final int NUM_PERSONAS_MAX = 15;
    public static final int TIEMPO_PERSONAS_COLA = 1*60*MS_CINE;

}
