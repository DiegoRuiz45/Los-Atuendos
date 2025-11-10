package com.losatuendos.service;

import com.example.Los.Atuendos.Models.Cliente;
import com.example.Los.Atuendos.Models.Empleado;
import com.example.Los.Atuendos.Models.Prenda;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.List;

@Component
public class ServicioAlquilerBuilder {

    private Cliente cliente;
    private Empleado empleado;
    private List<Prenda> prendas;
    private LocalDate fechaAlquiler;

    public ServicioAlquilerBuilder conCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    public ServicioAlquilerBuilder conEmpleado(Empleado empleado) {
        this.empleado = empleado;
        return this;
    }

    public ServicioAlquilerBuilder conPrendas(List<Prenda> prendas) {
        this.prendas = prendas;
        return this;
    }

    public ServicioAlquilerBuilder conFechaAlquiler(LocalDate fecha) {
        this.fechaAlquiler = fecha;
        return this;
    }

    public ServicioAlquiler build() {
        int consecutivo = GeneradorConsecutivo.getInstancia().getConsecutivo();
        return new ServicioAlquiler(consecutivo, LocalDate.now(), fechaAlquiler, cliente, empleado, prendas);
    }
}
