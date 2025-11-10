package com.example.Los.Atuendos.Services.decorator;

public class TrajeConPlastron implements ITraje {
    private final ITraje traje;

    public TrajeConPlastron(ITraje traje) {
        this.traje = traje;
    }

    @Override
    public String mostrar() {
        return traje.mostrar() + " + plastrón";
    }

    @Override
    public double getCosto() {
        return traje.getCosto() + 25000;
    }
}