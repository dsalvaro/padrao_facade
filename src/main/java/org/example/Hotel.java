package org.example;

public class Hotel {

    private static Hotel instancia = new Hotel();

    private Hotel() {}

    public static Hotel getInstancia() {
        return instancia;
    }

    public boolean verificarDisponibilidadeQuarto(Viagem viagem) {
        // Simulação
        return true; // Disponível
    }
}