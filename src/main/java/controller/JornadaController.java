package src.main.java.controller;
import java.util.ArrayList;
import java.util.List;

import src.main.java.model.Avo;
import src.main.java.model.Chapeuzinho;
import src.main.java.model.Lobo;
import src.main.java.model.Rota;
import src.main.java.view.TelaJornada;

public class JornadaController {


    private Chapeuzinho chapeuzinho;   
    private List<Rota>  rotas;         
    private Avo         avo;           
    private TelaJornada tela;


    public JornadaController() {
        this.tela = new TelaJornada();
        this.rotas = new ArrayList<>();
    }

    public void iniciarJornada() throws InterruptedException {
        tela.limparTela();
        System.out.println("=== JORNADA DA CHAPEUZINHO AMARELO ===\n");

  
        chapeuzinho = new Chapeuzinho("Chapeuzinho Amarelo");
        avo = new Avo();

        rotas.clear();
        rotas.add(new Rota("Segura",   false));
        rotas.add(new Rota("Perigosa", true));

        System.out.println("Bem-vinda, " + chapeuzinho.getNome() + "!");
        System.out.println("Sua avó está esperando os doces...\n");
        Thread.sleep(1500);

        tela.exibirMapa(rotas);
        int escolha = tela.solicitarEscolhaRota(rotas);

        if (escolha == -1) {
            tela.exibirResultado("Você decidiu não sair hoje. Até a próxima!");
            return;
        }

        Rota rotaEscolhida = escolherRota(rotas.get(escolha).getTipo());
        processarCaminho(rotaEscolhida);
    }

    public Rota escolherRota(String tipo) {
        for (Rota r : rotas) {
            if (r.getTipo().equalsIgnoreCase(tipo)) return r;
        }
        return rotas.get(0);
    }

    public void verificarEncontro(Rota rota) throws InterruptedException {
        if (rota.isPossuiLobo()) {
            System.out.println("\nVocê escuta barulhos na floresta...");
            Thread.sleep(1500);
            System.out.println("Um lobo aparece na sua frente!");
            Thread.sleep(1000);
            processarFuga(rota.getLobo());
        } else {
            System.out.println("\nO caminho está tranquilo...");
            Thread.sleep(2000);
            finalizarJornada(true);
        }
    }

    public void processarFuga(Lobo lobo) throws InterruptedException {
        String opc = "";
        while (true) {
            opc = tela.solicitarEntrada(
                "\nO que você quer fazer?\n(C)ontinuar e tentar fugir\n(V)oltar para casa\n> "
            );
            switch (opc) {
                case "C":
                    System.out.println("\nTentando fugir do lobo...");
                    Thread.sleep(2000);
                    boolean fugiu = fugir(lobo);
                    if (fugiu){
                        return; // finalizarJornada já foi chamado dentro de fugir()
                    }else{         
                        return; // morreu — encerra;
                    }        
                    
                case "V":
                    System.out.println("\nVoltando para casa em segurança...");
                    Thread.sleep(1500);
                    tela.exibirResultado("Você voltou para casa. A vovó terá que esperar...");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public boolean fugir(Lobo lobo) throws InterruptedException {
        // Aleatoriedade: ~30 % de chance de escapar
        boolean escapou = Math.random() > 0.7;

        if (escapou) {
            System.out.println("Você conseguiu despistar o lobo!");
            Thread.sleep(1500);
            finalizarJornada(true);
            return true;
        } else {
            chapeuzinho.setViva(false);
            tela.exibirResultado("O lobo foi mais rápido... Fim de jornada.");
            Thread.sleep(2000);
            finalizarJornada(false);
            return false;
        }
    }

    public void finalizarJornada(boolean sucesso) {
        if (sucesso) {
            avo.setRecebeuDoces(true);
            chapeuzinho.setPossuiDoces(false);
            tela.exibirResultado(
                "🎉 Você chegou à casa da vovó e entregou os doces!\n" +
                "A vovó está feliz. Fim da jornada!"
            );
        } else {
            tela.exibirResultado("💀 A jornada terminou mal desta vez. Tente novamente!");
        }
    }

    // ── Helpers privados ─────────────────────────────────────────────────────

    private void processarCaminho(Rota rota) throws InterruptedException {
        System.out.println("\nAndando pela rota " + rota.getTipo() + "...");
        Thread.sleep(2000);
        verificarEncontro(rota);
    }
}