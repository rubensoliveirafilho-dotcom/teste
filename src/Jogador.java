public class Jogador {
String nome;
int pontuacao;
int fase;
float tempoJogo;

public Jogador(String nome, int pontuacao, int fase, float tempoJogo) {
    this.nome = nome;
    this.pontuacao = pontuacao;
    this.fase = fase;
    this.tempoJogo = tempoJogo;
}

public void imprimir() {
    System.out.printf("[%d pts] %s | Fase: %d | Tempo: %.1f min", pontuacao, nome, fase, tempoJogo);
}
}