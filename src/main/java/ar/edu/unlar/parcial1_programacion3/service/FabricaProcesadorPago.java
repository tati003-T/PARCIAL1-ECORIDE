package ar.edu.unlar.parcial1_programacion3.service;

import ar.edu.unlar.parcial1_programacion3.model.BilleteraVirtual;
import ar.edu.unlar.parcial1_programacion3.model.ProcesadorPago;
import ar.edu.unlar.parcial1_programacion3.model.TarjetaDeCredito;

public class FabricaProcesadorPago {

    public static ProcesadorPago getProcesador(String metodo) {

        if (metodo.equalsIgnoreCase("TARJETA")) {
            return new TarjetaDeCredito();
        } else if (metodo.equalsIgnoreCase("BILLETERA")) {
            return new BilleteraVirtual();
        }

        return null;
    }
}