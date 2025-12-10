package org.example;

public class AgenciaPasseios {

    private static AgenciaPasseios instancia = new AgenciaPasseios();

    private AgenciaPasseios() {}

    public static AgenciaPasseios getInstancia() {
        return instancia;
    }

    public boolean verificarPasseios(Viagem viagem) {
        // Simulação
        return true; // Disponível
    }
}
