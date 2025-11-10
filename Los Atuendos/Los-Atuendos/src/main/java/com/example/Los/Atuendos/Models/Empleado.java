package com.example.Los.Atuendos.Models;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Empleado {
    @Id
    private int id;
    private String nombre;
    private String cargo;
    private String telefono;
    private String correo;
}