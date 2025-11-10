package com.example.Los.Atuendos.Services.factories;

@Component
public class FactoryDisfraz implements PrendaFactory {
    @Override
    public Prenda crearPrenda() {
        return new Disfraz();
    }
}