package sistemaatendimento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Atendimento {
    private Paciente paciente;
    private Medico medico;
    private LocalDateTime dataHora;

    public Atendimento(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        this.paciente = paciente;
        this.medico = medico;
        this.dataHora = dataHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Paciente %s atendido por %s em %s",
                paciente.getNome(), medico.toString(), dataHora.format(fmt));
    }
}