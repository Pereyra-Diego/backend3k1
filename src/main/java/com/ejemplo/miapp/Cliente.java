package com.ejemplo.miapp;

public class Cliente {
    String nombreEmpresa;
    String cuil;
    
    public Cliente() {
    }

    public Cliente(String nombreEmpresa, String cuil) {
        this.nombreEmpresa = nombreEmpresa;
        this.cuil = cuil;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getCuil() {
        return cuil;
    }

    public void setCuil(String cuil) {
        this.cuil = cuil;
    }

    @Override
    public String toString() {
        return "Cliente [nombreEmpresa=" + nombreEmpresa + ", cuil=" + cuil + "]";
    }

    
    
}
