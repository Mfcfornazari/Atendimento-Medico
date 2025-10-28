package sistemaatendimento;

public class Triagem {

    public int calcularPontuacao(int[] respostas) {
        int soma = 0;
        for (int r : respostas) soma += r;
        return soma;
    }

    public CorPrioridade classificar(int[] respostas) {
        int pontos = calcularPontuacao(respostas);
        if (pontos >= 5) return CorPrioridade.VERMELHO;
        if (pontos >= 4) return CorPrioridade.AMARELO;
        if (pontos >= 2) return CorPrioridade.VERDE;
        return CorPrioridade.AZUL;
    }
}