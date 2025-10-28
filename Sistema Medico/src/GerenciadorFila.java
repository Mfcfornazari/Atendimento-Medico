package sistemaatendimento;

import java.time.LocalDateTime;
import java.util.*;

public class GerenciadorFila {
    private PriorityQueue<Paciente> fila;
    private List<Atendimento> historico;

    public GerenciadorFila() {
        fila = new PriorityQueue<>();
        historico = new ArrayList<>();
    }

    public void adicionarPaciente(Paciente p) {
        fila.offer(p);
    }

    public Paciente atenderProximo(Medico medico) {
        Paciente p = fila.poll();
        if (p == null) return null;
        Atendimento a = new Atendimento(p, medico, LocalDateTime.now());
        historico.add(a);
        return p;
    }

    public List<Paciente> listarFila() {
        List<Paciente> lista = new ArrayList<>(fila);
        Collections.sort(lista);
        return lista;
    }

    public List<Atendimento> listarHistorico() {
        return historico;
    }
}