package org.cuatrovientos.psp;

public class Cliente {
    private String dni;

    public String getDni() {
        return dni;
    }

    public Cliente(String dni){
        this.dni = dni;
    }

    @Override public String toString(){
        return "Cliente [" + dni + "]";
    }
}
