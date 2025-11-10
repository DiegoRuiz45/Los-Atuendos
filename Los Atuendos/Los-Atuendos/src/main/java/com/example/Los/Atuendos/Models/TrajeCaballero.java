package com.example.Los.Atuendos.Models;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrajeCaballero extends Prenda {
    private String tipo;
    private String accesorio;

    @Override
    public String mostrarInfo() {
        return "Traje de caballero tipo " + tipo + " con " + accesorio;
    }
}