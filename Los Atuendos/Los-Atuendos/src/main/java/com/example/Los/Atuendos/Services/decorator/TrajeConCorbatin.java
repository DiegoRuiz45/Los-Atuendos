package com.example.Los.Atuendos.Services.decorator;

public class TrajeConCorbatin implements ITraje {
    private final ITraje traje;

    public TrajeConCorbatin(ITraje traje) {
        this.traje = traje;
    }

    @Override
    public String mostrar() {
        return traje.mostrar() + " + corbatín";
    }

    @Override
    public double getCosto() {
        return traje.getCosto() + 15000;
    }
}