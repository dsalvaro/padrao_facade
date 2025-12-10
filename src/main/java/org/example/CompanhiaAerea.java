package org.example;

public class CompanhiaAerea {

    private static CompanhiaAerea instancia = new CompanhiaAerea();

    private CompanhiaAerea() {}

    public static CompanhiaAerea getInstancia() {
        return instancia;
    }

    public boolean verificarDisponibilidadePassagem(Viagem viagem) {
        // Simulação
        return true; // Disponível
    }
}