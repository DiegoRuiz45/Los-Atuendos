package com.example.Los.Atuendos.Controllers;

import com.example.Los.Atuendos.Models.ServicioAlquiler;
import com.example.Los.Atuendos.Services.ServicioAlquilerBuilder;
import com.example.Los.Atuendos.Services.ServicioAlquilerService;
import com.example.Los.Atuendos.dto.AlquilerRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/alquileres")
public class NegocioAlquilerFacade {

    private final ServicioAlquilerBuilder builder;
    private final ServicioAlquilerService servicioService;

    public NegocioAlquilerFacade(ServicioAlquilerBuilder builder, ServicioAlquilerService servicioService) {
        this.builder = builder;
        this.servicioService = servicioService;
    }

    @PostMapping("/registrar")
    public ResponseEntity<String> registrarAlquiler(@RequestBody AlquilerRequest request) {
        ServicioAlquiler servicio = builder
                .conCliente(request.getCliente())
                .conEmpleado(request.getEmpleado())
                .conPrendas(request.getPrendas())
                .conFechaAlquiler(request.getFechaAlquiler())
                .build();

        servicioService.guardarServicio(servicio);
        return ResponseEntity.ok("Servicio registrado correctamente con número: " + servicio.getNumero());
    }
}
