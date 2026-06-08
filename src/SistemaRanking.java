import java.util.InputMismatchException;
import java.util.Scanner;




public class SistemaRanking {

    public static void exibirMenu() {
        System.out.println("=========================================");
        System.out.println("      SISTEMA DE RANKING DE PONTUAÇÕES     ");
        System.out.println("=========================================");
        System.out.println("1. Inserir jogador");
        System.out.println("2. Buscar jogador pela pontuação");
        System.out.println("3. Remover jogador");
        System.out.println("4. Mostrar ranking em ordem crescente");
        System.out.println("5. Mostrar maior pontuação");
        System.out.println("6. Mostrar menor pontuação");
        System.out.println("7. Mostrar quantidade de jogadores");
        System.out.println("8. Mostrar altura da árvore");
        System.out.println("9. Exibir jogadores em pré-ordem");
        System.out.println("10. Exibir jogadores em pós-ordem");
        System.out.println("11. Encerrar sistema");
        System.out.print("Escolha uma opção: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArvoreRanking arvore = new ArvoreRanking();
        int opcao = 0;

        do {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.println("--- Inserir Novo Jogador ---");
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Pontuação: ");
                        int pontuacao = scanner.nextInt();
                        System.out.print("Fase alcançada: ");
                        int fase = scanner.nextInt();
                        System.out.print("Tempo de jogo (em minutos): ");
                        float tempoJogo = scanner.nextFloat();

                        Jogador novoJogador = new Jogador(nome, pontuacao, fase, tempoJogo);
                        arvore.raiz = arvore.inserir(arvore.raiz, novoJogador);
                        System.out.println("Jogador inserido com sucesso!");
                        break;

                    case 2:
                        System.out.print("Digite a pontuação a buscar: ");
                        int ptsBusca = scanner.nextInt();
                        No encontrado = arvore.buscar(arvore.raiz, ptsBusca);
                        if (encontrado != null) {
                            System.out.println("Jogador Encontrado:");
                            encontrado.jogador.imprimir();
                        } else {
                            System.out.println("Nenhum jogador com essa pontuação encontrado.");
                        }
                        break;

                    case 3:
                        System.out.print("Digite a pontuação do jogador a ser removido: ");
                        int ptsRemover = scanner.nextInt();
                        if (arvore.buscar(arvore.raiz, ptsRemover) != null) {
                            arvore.raiz = arvore.remover(arvore.raiz, ptsRemover);
                            System.out.println("Jogador removido com sucesso!");
                        } else {
                            System.out.println("Jogador não encontrado.");
                        }
                        break;

                    case 4:
                        System.out.println("--- Ranking em Ordem Crescente ---");
                        if (arvore.raiz == null) System.out.println("O ranking está vazio.");
                        else arvore.exibirEmOrdem(arvore.raiz);
                        break;

                    case 5:
                        No maximo = arvore.encontrarMaximo(arvore.raiz);
                        if (maximo != null) {
                            System.out.println("--- Maior Pontuação ---");
                            maximo.jogador.imprimir();
                        } else System.out.println("O ranking está vazio.");
                        break;

                    case 6:
                        No minimo = arvore.encontrarMinimo(arvore.raiz);
                        if (minimo != null) {
                            System.out.println("--- Menor Pontuação ---");
                            minimo.jogador.imprimir();
                        } else System.out.println("O ranking está vazio.");
                        break;

                    case 7:
                        System.out.println("Quantidade total de jogadores: " + arvore.contarJogadores(arvore.raiz));
                        break;

                    case 8:
                        System.out.println("Altura da árvore: " + arvore.calcularAltura(arvore.raiz));
                        break;

                    case 9:
                        System.out.println("--- Jogadores (Pré-Ordem) ---");
                        if (arvore.raiz == null) System.out.println("A árvore está vazia.");
                        else arvore.exibirPreOrdem(arvore.raiz);
                        break;

                    case 10:
                        System.out.println("--- Jogadores (Pós-Ordem) ---");
                        if (arvore.raiz == null) System.out.println("A árvore está vazia.");
                        else arvore.exibirPosOrdem(arvore.raiz);
                        break;

                    case 11:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite um número correto.");
                scanner.nextLine();
            }
        } while (opcao != 11);

        scanner.close();
    }
}

