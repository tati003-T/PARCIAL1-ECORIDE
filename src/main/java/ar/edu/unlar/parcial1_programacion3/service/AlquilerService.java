package ar.edu.unlar.parcial1_programacion3.service;

import ar.edu.unlar.parcial1_programacion3.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlquilerService {

    private final List<EstacionAnclaje> estaciones = new ArrayList<>();
    private final List<Cliente> usuarios = new ArrayList<>();

    // Constructor → carga datos en memoria
    public AlquilerService() {
        inicializarDatosEnMemoria();
    }

    // MÉTODO PRINCIPAL DEL PARCIAL
    public String procesarDesbloqueo(String idUsuario, String patente, String metodoPago) {

        // 1. Buscar vehículo en estaciones
        EstacionAnclaje estacionOrigen = null;
        Vehiculo vehiculoEncontrado = null;

        for (EstacionAnclaje estacion : estaciones) {
            Vehiculo v = estacion.buscarVehiculoPorPatente(patente);
            if (v != null) {
                vehiculoEncontrado = v;
                estacionOrigen = estacion;
                break;
            }
        }

        // VALIDACIÓN 1: Vehículo no encontrado
        if (vehiculoEncontrado == null) {
            throw new RuntimeException("Vehículo No Encontrado");
        }

        // VALIDACIÓN 2: Batería insuficiente
        if (vehiculoEncontrado.getPorcentajeBateria() < 15) {
            throw new RuntimeException("Batería Insuficiente");
        }

        // 2. Buscar usuario
        Cliente clienteActual = buscarUsuarioPorId(idUsuario);
        if (clienteActual == null) {
            throw new RuntimeException("Usuario no registrado");
        }

        // 3. Calcular tarifa
        double tarifaBase = vehiculoEncontrado.calcularTarifa();

        // 4. Aplicar descuento
        double importeFinal = clienteActual.aplicarDescuento(tarifaBase);

        // 5. Obtener procesador de pago
        ProcesadorPago procesador = FabricaProcesadorPago.getProcesador(metodoPago);

        if (procesador == null) {
            throw new RuntimeException("Método de pago inválido");
        }

        // 6. Procesar pago
        procesador.procesarPago(importeFinal);

        // 7. Eliminar vehículo de la estación
        estacionOrigen.eliminarVehiculo(vehiculoEncontrado);

        // 8. Respuesta final
        return "Desbloqueo exitoso. Rodado: " + vehiculoEncontrado.getPatente()
                + " retirado de la estación '" + estacionOrigen.getNombre()
                + "'. Monto cobrado: $" + String.format("%.2f", importeFinal);
    }

    //Buscar usuario
    private Cliente buscarUsuarioPorId(String idUsuario) {
        for (Cliente c : usuarios) {
            if (c.getIdUsuario().equals(idUsuario)) {
                return c;
            }
        }
        return null;
    }

    // Datos en memoria (IMPORTANTE para probar)
    private void inicializarDatosEnMemoria() {

        // Usuarios
        usuarios.add(new UsuarioRegular("USR-001", "Candela Ochoa"));
        usuarios.add(new UsuarioPremium("USR-002", "Juan Perez", 0.15));

        // Vehículos
        List<Vehiculo> vehiculosCentro = new ArrayList<>();
        List<Vehiculo> vehiculosNorte = new ArrayList<>();

        vehiculosCentro.add(new Monopatin("MONO-111", 85, 300.0, true));
        vehiculosCentro.add(new Monopatin("MONO-222", 12, 300.0, false)); // batería baja

        vehiculosNorte.add(new BicicletaElectrica("BICI-333", 90, 450.0, 1200));

        // Estaciones
        estaciones.add(new EstacionAnclaje("Estación Centro", vehiculosCentro));
        estaciones.add(new EstacionAnclaje("Estación Norte", vehiculosNorte));
    }
}