package ar.edu.unlar.parcial1_programacion3.model;

public class BicicletaElectrica extends Vehiculo {

    private int capacidadCanasto;

    public BicicletaElectrica(String patente, int porcentajeBateria, double tarifaFija, int capacidadCanasto) {
        super(patente, porcentajeBateria, tarifaFija);
        this.capacidadCanasto = capacidadCanasto;
    }

    @Override
    public double calcularTarifa() {
        return tarifaFija;
    }
}
