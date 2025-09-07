package com.ejemplo.miapp;

public class Terrestre extends Viaje {
    int proviciasVisitadas;
    int cantidadPasajeros;
    
    public Terrestre(String codigo, int nroReserva, double precio, int tipo, Cliente cliente, int proviciasVisitadas,
            int cantidadPasajeros) {
        super(codigo, nroReserva, precio, tipo, cliente);
        this.proviciasVisitadas = proviciasVisitadas;
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
    
}
