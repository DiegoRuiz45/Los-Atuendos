package com.example.Los.Atuendos.dto;

@Data
public class AlquilerRequest {
    private Cliente cliente;
    private Empleado empleado;
    private List<Prenda> prendas;
    private LocalDate fechaAlquiler;
}
