package com.example.Los.Atuendos.Repositories;

public interface RepositorioPrenda {
    void guardar(Prenda prenda);
    Optional<Prenda> consultar(String referencia);
}
