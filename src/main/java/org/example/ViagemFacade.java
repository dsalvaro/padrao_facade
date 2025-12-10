package org.example;

public class ViagemFacade {

    public static boolean verificarDisponibilidade(Viagem viagem) {

        if (!CompanhiaAerea.getInstancia().verificarDisponibilidadePassagem(viagem)) {
            return false;
        }

        if (!Hotel.getInstancia().verificarDisponibilidadeQuarto(viagem)) {
            return false;
        }

        if (!AgenciaPasseios.getInstancia().verificarPasseios(viagem)) {
            return false;
        }

        if (!SeguroViagem.getInstancia().verificarCobertura(viagem)) {
            return false;
        }

        return true;
    }
}