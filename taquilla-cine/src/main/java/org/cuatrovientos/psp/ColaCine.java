package org.cuatrovientos.psp;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ColaCine {
    private List<Cliente> clientesEsperando;
    private List<Cliente> clientesConEntrada;

    public ColaCine(){
        this.clientesEsperando = new ArrayList<>();
        this.clientesConEntrada = new ArrayList<>();
    }        

    public void agregarClienteCola(Cliente cliente){
        this.clientesEsperando.add(cliente);
    }

    public Cliente recuperarSiguienteCliente(){

        if (clientesConEntrada.size() < ConfiguracionDelCine.NUM_ASIENTOS){
            Cliente clienteEsperando = null;

            try{
                clienteEsperando = this.clientesEsperando.getFirst();
            }catch(NoSuchElementException e){
                return null;
            }

            this.clientesEsperando.remove(clienteEsperando);
            this.clientesConEntrada.add(clienteEsperando);
            return clienteEsperando;
        }
        return null;
    }
}
