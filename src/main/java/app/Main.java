package src.main.java.app;

import src.main.java.controller.JornadaController;
import src.main.java.view.TelaJornada;
public class Main {

    public static void main(String[] args) {
        TelaJornada tela = new TelaJornada();
        JornadaController controlador = new JornadaController();

        tela.limparTela();
        System.out.println("=== JORNADA DA CHAPEUZINHO AMARELO ===");

        String opc = "";
        while (!opc.equals("F")) {
            System.out.println("\n(I)niciar Jornada");
            System.out.println("(F)inalizar Programa");
            opc = tela.solicitarEntrada("> ");

            switch (opc) {
                case "I":
                    try {
                        controlador.iniciarJornada();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("Jornada interrompida.");
                    }
                    break;
                case "F":
                    System.out.println("Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}