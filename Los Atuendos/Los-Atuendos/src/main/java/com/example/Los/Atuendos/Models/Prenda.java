package com.example.Los.Atuendos.Models;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Prenda {

    @Id
    private String referencia;
    private String color;
    private String marca;
    private String talla;
    private double valorAlquiler;

    public abstract String mostrarInfo();
}