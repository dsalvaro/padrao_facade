package org.example;

public class SeguroViagem {

    private static SeguroViagem instancia = new SeguroViagem();

    private SeguroViagem() {}

    public static SeguroViagem getInstancia() {
        return instancia;
    }

    public boolean verificarCobertura(Viagem viagem) {
        // Simulação
        return true;
    }
}