package ar.edu.unlar.parcial1_programacion3.model;

public class UsuarioPremium extends Cliente {

    private double porcentajeDescuento;

    public UsuarioPremium(String idUsuario, String nombreCompleto, double porcentajeDescuento) {
        super(idUsuario, nombreCompleto);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto - (monto * porcentajeDescuento);
    }
}
