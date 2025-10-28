package sistemaatendimento;

public class Medico extends Pessoa {

    public Medico(String nome) {
        super(nome);
    }

    @Override
    public String toString() {
        return "Dr(a). " + getNome();
    }
}