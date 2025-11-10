package com.example.Los.Atuendos.Models;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Disfraz extends Prenda {
    private String nombre;

    @Override
    public String mostrarInfo() {
        return "Disfraz de " + nombre;
    }
}