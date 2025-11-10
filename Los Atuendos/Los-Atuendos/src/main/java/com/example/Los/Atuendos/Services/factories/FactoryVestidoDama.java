package com.example.Los.Atuendos.Services.factories;

@Component
public class FactoryVestidoDama implements PrendaFactory {
    @Override
    public Prenda crearPrenda() {
        return new VestidoDama();
    }
}