package com.example.Los.Atuendos.Services.decorator;

public class TrajeConCorbata implements ITraje {
    private final ITraje traje;

    public TrajeConCorbata(ITraje traje) {
        this.traje = traje;
    }

    @Override
    public String mostrar() {
        return traje.mostrar() + " + corbata";
    }

    @Override
    public double getCosto() {
        return traje.getCosto() + 20000;
    }
}
