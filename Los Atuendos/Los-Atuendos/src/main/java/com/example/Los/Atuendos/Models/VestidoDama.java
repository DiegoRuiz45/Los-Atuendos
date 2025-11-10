package com.example.Los.Atuendos.Models;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VestidoDama extends Prenda {
    private boolean pedreria;
    private boolean largo;
    private int piezas;

    @Override
    public String mostrarInfo() {
        return "Vestido de dama - " + getMarca() + " (" + getTalla() + ")";
    }
}