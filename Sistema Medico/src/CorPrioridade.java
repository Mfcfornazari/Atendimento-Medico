package sistemaatendimento;

public enum CorPrioridade {
    VERMELHO(1), AMARELO(2), VERDE(3), AZUL(4);

    private final int nivel;

    CorPrioridade(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}