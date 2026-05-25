package ar.edu.unlar.parcial1_programacion3.model;

public class TarjetaDeCredito implements ProcesadorPago {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Cobro exitoso de $" + String.format("%.2f", monto) + " realizado con Tarjeta de Credito");
    }
    
}
