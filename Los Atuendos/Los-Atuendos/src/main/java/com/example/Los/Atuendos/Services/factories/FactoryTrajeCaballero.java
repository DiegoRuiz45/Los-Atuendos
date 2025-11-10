package com.example.Los.Atuendos.Services.factories;

@Component
public class FactoryTrajeCaballero implements PrendaFactory {
    @Override
    public Prenda crearPrenda() {
        return new TrajeCaballero();
    }
}