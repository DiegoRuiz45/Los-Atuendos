package com.example.Los.Atuendos.Services;

public class GeneradorConsecutivo {
    private static GeneradorConsecutivo instancia;
    private int contador = 1000;

    private GeneradorConsecutivo() {}

    public static synchronized GeneradorConsecutivo getInstancia() {
        if (instancia == null) {
            instancia = new GeneradorConsecutivo();
        }
        return instancia;
    }

    public int getConsecutivo() {
        return ++contador;
    }
}