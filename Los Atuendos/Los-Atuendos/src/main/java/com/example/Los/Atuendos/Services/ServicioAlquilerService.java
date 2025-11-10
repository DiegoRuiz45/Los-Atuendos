package com.example.Los.Atuendos.Services;

@Service
public class ServicioAlquilerService {

    @Autowired
    private JpaPrendaRepository jpaRepo;

    public void guardarServicio(ServicioAlquiler servicio) {
        servicio.getPrendas().forEach(prenda -> jpaRepo.save(prenda));
        System.out.println("Servicio guardado exitosamente en memoria.");
    }
}