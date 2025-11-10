package com.example.Los.Atuendos.Services.composite;

public class TandaLavado implements ILavanderiaComponente {

    private List<ILavanderiaComponente> prendas = new ArrayList<>();

    public void agregar(ILavanderiaComponente componente) {
        prendas.add(componente);
    }

    @Override
    public void mostrar() {
        System.out.println("Tanda de lavado:");
        prendas.forEach(ILavanderiaComponente::mostrar);
    }

    @Override
    public int contarPrendas() {
        return prendas.stream().mapToInt(ILavanderiaComponente::contarPrendas).sum();
    }

    public void enviarLavado() {
        System.out.println("Enviando " + contarPrendas() + " prendas a lavandería...");
    }
}