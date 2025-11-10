package com.example.Los.Atuendos.Services.decorator;

public class TrajeBase implements ITraje {
    @Override
    public String mostrar() {
        return "Traje básico";
    }

    @Override
    public double getCosto() {
        return 100000;
    }
}