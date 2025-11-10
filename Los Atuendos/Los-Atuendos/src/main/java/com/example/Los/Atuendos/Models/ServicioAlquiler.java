package com.example.Los.Atuendos.Models;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServicioAlquiler {
    @Id
    private int numero;
    private LocalDate fechaSolicitud;
    private LocalDate fechaAlquiler;

    @ManyToOne(cascade = CascadeType.ALL)
    private Cliente cliente;

    @ManyToOne(cascade = CascadeType.ALL)
    private Empleado empleado;

    @ManyToMany(cascade = CascadeType.ALL)
    private List<Prenda> prendas;
}