package com.example.Los.Atuendos.Services.composite;

public class PrendaItem implements ILavanderiaComponente {
    private String referencia;

    public PrendaItem(String referencia) {
        this.referencia = referencia;
    }

    @Override
    public void mostrar() {
        System.out.println("Prenda individual: " + referencia);
    }

    @Override
    public int contarPrendas() {
        return 1;
    }
}