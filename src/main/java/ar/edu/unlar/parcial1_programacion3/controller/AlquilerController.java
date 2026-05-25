package ar.edu.unlar.parcial1_programacion3.controller;

import ar.edu.unlar.parcial1_programacion3.service.AlquilerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alquileres")
public class AlquilerController {

    private final AlquilerService alquilerService;

    // ✔ Inyección por constructor (perfecto)
    public AlquilerController(AlquilerService alquilerService) {
        this.alquilerService = alquilerService;
    }

    // Clase interna para el JSON
    public static class DesbloqueoRequest {
        private String idUsuario;
        private String patente;
        private String metodoPago;

        public String getIdUsuario() {
            return idUsuario;
        }

        public void setIdUsuario(String idUsuario) {
            this.idUsuario = idUsuario;
        }

        public String getPatente() {
            return patente;
        }

        public void setPatente(String patente) {
            this.patente = patente;
        }

        public String getMetodoPago() {
            return metodoPago;
        }

        public void setMetodoPago(String metodoPago) {
            this.metodoPago = metodoPago;
        }
    }

    // ENDPOINT FINAL
    @GetMapping("/desbloquear")
    public ResponseEntity<String> desbloquearVehiculo(@RequestBody DesbloqueoRequest request) {

        try {

            // Validación básica
            if (request.getIdUsuario() == null ||
                request.getPatente() == null ||
                request.getMetodoPago() == null) {

                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Error: Todos los campos son obligatorios.");
            }

            // Llamada al service
            String resultado = alquilerService.procesarDesbloqueo(
                    request.getIdUsuario(),
                    request.getPatente(),
                    request.getMetodoPago()
            );

            return ResponseEntity.ok(resultado);

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error de Negocio: " + e.getMessage());
        }
    }
}