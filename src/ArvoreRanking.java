class ArvoreRanking {
    No raiz;

    public ArvoreRanking() {
        this.raiz = null;
    }


    public No inserir(No atual, Jogador j) {
        if (atual == null) {
            return new No(j);
        }
        if (j.pontuacao < atual.jogador.pontuacao) {
            atual.esq = inserir(atual.esq, j);
        } else if (j.pontuacao > atual.jogador.pontuacao) {
            atual.dir = inserir(atual.dir, j);
        } else {
            System.out.println("Jogador com essa pontuação já existe! Pontuações devem ser únicas.");
        }
        return atual;
    }


    public No buscar(No atual, int pontuacao) {
        if (atual == null || atual.jogador.pontuacao == pontuacao) {
            return atual;
        }
        if (pontuacao < atual.jogador.pontuacao) {
            return buscar(atual.esq, pontuacao);
        }
        return buscar(atual.dir, pontuacao);
    }


    public No encontrarMinimo(No atual) {
        if (atual == null) return null;
        else if (atual.esq == null) return atual;
        return encontrarMinimo(atual.esq);
    }

    public No encontrarMaximo(No atual) {
        if (atual == null) return null;
        else if (atual.dir == null) return atual;
        return encontrarMaximo(atual.dir);
    }


    public No remover(No atual, int pontuacao) {
        if (atual == null) return null;

        if (pontuacao < atual.jogador.pontuacao) {
            atual.esq = remover(atual.esq, pontuacao);
        } else if (pontuacao > atual.jogador.pontuacao) {
            atual.dir = remover(atual.dir, pontuacao);
        } else {

            if (atual.esq == null) return atual.dir;
            if (atual.dir == null) return atual.esq;


            No temp = encontrarMinimo(atual.dir);
            atual.jogador = temp.jogador;
            atual.dir = remover(atual.dir, temp.jogador.pontuacao);
        }
        return atual;
    }


    public void exibirEmOrdem(No atual) {
        if (atual != null) {
            exibirEmOrdem(atual.esq);
            atual.jogador.imprimir();
            exibirEmOrdem(atual.dir);
        }
    }


    public void exibirPreOrdem(No atual) {
        if (atual != null) {
            atual.jogador.imprimir();
            exibirPreOrdem(atual.esq);
            exibirPreOrdem(atual.dir);
        }
    }


    public void exibirPosOrdem(No atual) {
        if (atual != null) {
            exibirPosOrdem(atual.esq);
            exibirPosOrdem(atual.dir);
            atual.jogador.imprimir();
        }
    }


    public int contarJogadores(No atual) {
        if (atual == null) return 0;
        return 1 + contarJogadores(atual.esq) + contarJogadores(atual.dir);
    }


    public int calcularAltura(No atual) {
        if (atual == null) return -1;
        int altEsq = calcularAltura(atual.esq);
        int altDir = calcularAltura(atual.dir);
        return Math.max(altEsq, altDir) + 1;
    }
}