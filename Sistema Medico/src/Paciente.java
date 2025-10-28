package sistemaatendimento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Paciente extends Pessoa implements Comparable<Paciente> {
    private int id;
    private LocalDateTime chegada;
    private CorPrioridade prioridade;
    private int pontuacao;

    public Paciente(int id, String nome, LocalDateTime chegada) {
        super(nome);
        this.id = id;
        this.chegada = chegada;
        this.prioridade = CorPrioridade.AZUL;
        this.pontuacao = 0;
    }

    public int getId() { return id; }
    public LocalDateTime getChegada() { return chegada; }
    public CorPrioridade getPrioridade() { return prioridade; }
    public void setPrioridade(CorPrioridade prioridade) { this.prioridade = prioridade; }
    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int pontuacao) { this.pontuacao = pontuacao; }

    @Override
    public int compareTo(Paciente outro) {
        int comp = Integer.compare(this.prioridade.getNivel(), outro.prioridade.getNivel());
        if (comp != 0) return comp;
        return this.chegada.compareTo(outro.chegada);
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("ID:%d | %s | Chegada:%s | Prioridade:%s | Pontuação:%d",
                id, getNome(), chegada.format(fmt), prioridade, pontuacao);
    }
}