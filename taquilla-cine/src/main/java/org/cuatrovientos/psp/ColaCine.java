package org.cuatrovientos.psp;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;

public class ColaCine {
    private List<Cliente> clientesEsperando;
    private List<Cliente> clientesConEntrada;
    private Semaphore semaforoColaCine = new Semaphore(1);

    public ColaCine(){
        this.clientesEsperando = new ArrayList<>();
        this.clientesConEntrada = new ArrayList<>();
    }        

    public void agregarClienteCola(Cliente cliente) throws InterruptedException{
        semaforoColaCine.acquire();
        this.clientesEsperando.add(cliente);
        semaforoColaCine.release();
    }

    public Cliente recuperarSiguienteCliente() throws InterruptedException{

        Cliente clienteEsperando = null;
        semaforoColaCine.acquire(); //ANNE: se pone aqui por si llegan 2 taquillas a la vez y solo queda 1 asiento

        try {

            if (clientesConEntrada.size() < ConfiguracionDelCine.NUM_ASIENTOS && clientesEsperando.size() > 0){
                clienteEsperando = this.clientesEsperando.getFirst(); //ANNE: si no se pone sigue valiendo null
                this.clientesEsperando.remove(clienteEsperando);
                this.clientesConEntrada.add(clienteEsperando);
                return clienteEsperando;
            }

        } catch (NoSuchElementException e) {

            return null;

        }finally{
            semaforoColaCine.release();
        }

        return null;
    }

    public boolean estaLlenoElCine(){
        if (clientesConEntrada.size() < ConfiguracionDelCine.NUM_ASIENTOS){
            return false;
        }
        return true;
    }

    @Override
	public String toString() {
        return "Cine: [" + clientesConEntrada.size() + " entradas vendidas], [" + clientesEsperando.size() + " clientes sin entrada]"; 
    }

}
