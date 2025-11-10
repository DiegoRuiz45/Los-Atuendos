package com.example.Los.Atuendos.Models;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    private int id;
    private String nombre;
    private String direccion;
    private String telefono;
    private String correo;
}