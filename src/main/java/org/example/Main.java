package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Viagem viagem = new Viagem("Álvaro Davi");
        boolean disponivel = ViagemFacade.verificarDisponibilidade(viagem);

        System.out.println(disponivel ?
                "Viagem disponível!" :
                "Viagem não pode ser realizada.");
    }
}