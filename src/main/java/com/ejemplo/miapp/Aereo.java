package com.ejemplo.miapp;

public class Aereo extends Viaje {
    int millasAcumuladas;
    String codAerolinea;
    
    public Aereo(String codigo, int nroReserva, double precio, int tipo, Cliente cliente, int millasAcumuladas,
            String codAerolinea) {
        super(codigo, nroReserva, precio, tipo, cliente);
        this.millasAcumuladas = millasAcumuladas;
        this.codAerolinea = codAerolinea;
    }
    
    
}
