package ar.edu.unlar.parcial1_programacion3.model;

public class Monopatin extends Vehiculo {

    private boolean amortiguacionReforzada;

    public Monopatin(String patente, int porcentajeBateria, double tarifaFija, boolean amortiguacion) {
        super(patente, porcentajeBateria, tarifaFija);
        this.amortiguacionReforzada = amortiguacion;
    }

    @Override
    public double calcularTarifa() {
        if (amortiguacionReforzada) {
            return tarifaFija + 50;
        }
        return tarifaFija;
    }
}