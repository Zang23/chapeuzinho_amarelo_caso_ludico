package src.main.java.view;
import java.util.List;
import java.util.Scanner;

import src.main.java.model.Rota;

public class TelaJornada {

    private final Scanner sc = new Scanner(System.in);

    public void exibirMapa(List<Rota> rotas) {
        System.out.println("\n=== MAPA DE ROTAS ===");
        for (int i = 0; i < rotas.size(); i++) {
            Rota r = rotas.get(i);
            System.out.printf("  [%d] Rota %s%n", i + 1, r.getTipo());
        }
        System.out.println("=====================");
    }

    public void exibirResultado(String mensagem) {
        System.out.println("\n" + mensagem);
    }


  
    public int solicitarEscolhaRota(List<Rota> rotas) {
        while (true) {
            System.out.print("Escolha uma rota (número) ou 0 para voltar: ");
            String entrada = sc.nextLine().trim();
            try {
                int opc = Integer.parseInt(entrada);
                if (opc == 0){
                    return -1;
                } 

                if (opc >= 1 && opc <= rotas.size()){
                    return opc - 1;
                } 
            } catch (NumberFormatException ignored) {}
            System.out.println("Opção inválida, tente novamente.");
        }
    }

    public String solicitarEntrada(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim().toUpperCase();
    }

    public void limparTela() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}