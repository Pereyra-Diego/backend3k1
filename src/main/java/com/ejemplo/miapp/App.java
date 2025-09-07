package com.ejemplo.miapp;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class App {
    public static void main(String[] args) {
        String archivo = "src\\main\\java\\com\\ejemplo\\miapp\\viajes.csv";
        Map<String, Cliente> mapaClientes = new HashMap<>();
        List<Viaje> viajes = new ArrayList<>();
        int totalPasajeros = 0;
        int totalMillas = 0;
        int totalContenedores = 0;
        double costoAcumulado = 0;
        int viajeTipo1 = 0, viajeTipo2 = 0, viajeTipo3 = 0;

        try (Scanner sc = new Scanner(new File(archivo))) {
            if (sc.hasNextLine()) {
                sc.nextLine(); // Saltear la primera línea (encabezados)
            }
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] datos = linea.split(";");

                String codigo = datos[0]; // clave
                int nroReserva = Integer.parseInt(datos[1]);
                double precio = Double.parseDouble(datos[2]);
                int tipo = Integer.parseInt(datos[3]);
                int millas = Integer.parseInt(datos[4]);
                int pasajeros = Integer.parseInt(datos[7]);
                int contenedores = Integer.parseInt(datos[8]);
                double costoPorKilo = Double.parseDouble(datos[9]);
                double pesoTransportado = Double.parseDouble(datos[10]);
                String nombreEmpresa = datos[11];
                String cuit = datos[12];

                Cliente cliente = new Cliente(nombreEmpresa, cuit);
                Viaje viaje = new Viaje(codigo, nroReserva, precio, tipo, cliente);
                viajes.add(viaje);

                switch (tipo) {
                    case 1:
                        viajeTipo1++;
                        break;
                    case 2:
                        viajeTipo2++;
                        break;
                    case 3:
                        viajeTipo3++;
                        Maritimo viajeMaritimo = new Maritimo(codigo, nroReserva, precio, tipo, cliente,
                                contenedores, costoPorKilo, pesoTransportado);
                        if (viajeMaritimo.getCantidadContenedores() >= 117) { 
                            costoAcumulado += viajeMaritimo.calcularCosto();//el metodo no esta teniendo en cuenta cuantos contenedores tiene
                        }
                        break;
                    default:
                        System.out.println("Viaje de tipo desconocido: " + tipo);
                        break;
                }

                mapaClientes.put(cuit, cliente);
                totalPasajeros += pasajeros;
                totalMillas += millas;
                totalContenedores += contenedores;

            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        int cantidadClientes = mapaClientes.size();
        System.out.println("Cantidad de clientes distintos: " + cantidadClientes);

        System.out.println("Cantidad de viajes Aereos:" + viajeTipo1);
        System.out.println("Cantidad de viajes Terrestre:" + viajeTipo2);
        System.out.println("Cantidad de viajes Maritimo:" + viajeTipo3);
        System.out.println("total de pasajeros:" + totalPasajeros);
        System.out.println("total de millas:" + totalMillas);
        System.out.println("total de contenedores:" + totalContenedores);
        System.out.println("Costo acumulado de viajes marítimos: " + costoAcumulado);

        /*
         * String cuitBuscado = "30-82972447-9";
         * Cliente encontrado = mapaClientes.get(cuitBuscado);
         * System.out.println(v.tipo);
         * System.out.println("ArrayList:");
         * for (Viaje v : viajes) {
         * System.out.println(v);
         * }
         * if (encontrado != null) {
         * System.out.println("Cliente encontrado: " + encontrado);
         * } else {
         * System.out.println("No existe cliente con documento " + cuitBuscado);
         * }
         */

    }
}
