package ar.edu.unlar.parcial1_programacion3.model;

import java.util.List;

public class EstacionAnclaje {

    private String nombre;
    private List<Vehiculo> vehiculosDisponibles;

    public EstacionAnclaje(String nombre, List<Vehiculo> vehiculos) {
        this.nombre = nombre;
        this.vehiculosDisponibles = vehiculos;
    }

    public String getNombre() {
        return nombre;
    }

    public Vehiculo buscarVehiculoPorPatente(String patente) {
        for (Vehiculo v : vehiculosDisponibles) {
            if (v.getPatente().equals(patente)) {
                return v;
            }
        }
        return null;
    }

    public void eliminarVehiculo(Vehiculo vehiculo) {
        vehiculosDisponibles.remove(vehiculo);
    }
}
