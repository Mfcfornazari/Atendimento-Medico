package sistemaatendimento;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Principal {
    private static GerenciadorFila gerenciador = new GerenciadorFila();
    private static Triagem triagem = new Triagem();
    private static Scanner sc = new Scanner(System.in);
    private static int proximoId = 1;

    public static void main(String[] args) {
        carregarPacientesIniciais();
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n--- SISTEMA DE ATENDIMENTO MÉDICO ---");
            System.out.println("1 - Cadastrar paciente e fazer triagem");
            System.out.println("2 - Mostrar fila");
            System.out.println("3 - Atender próximo paciente");
            System.out.println("4 - Mostrar histórico");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            String op = sc.nextLine();

            switch (op) {
                case "1": cadastrarPaciente(); break;
                case "2": mostrarFila(); break;
                case "3": atenderProximo(); break;
                case "4": mostrarHistorico(); break;
                case "5": rodando = false; break;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarPaciente() {
        System.out.print("Nome do paciente: ");
        String nome = sc.nextLine();
        Paciente p = new Paciente(proximoId++, nome, LocalDateTime.now());

        System.out.println("\nResponda as perguntas com 0 (não) ou 1 (sim):");
        int[] respostas = new int[5];
        System.out.print("1) Está sentindo dor intensa? ");
        respostas[0] = Integer.parseInt(sc.nextLine());
        System.out.print("2) Está com febre alta? ");
        respostas[1] = Integer.parseInt(sc.nextLine());
        System.out.print("3) Tem dificuldade para respirar? ");
        respostas[2] = Integer.parseInt(sc.nextLine());
        System.out.print("4) Teve desmaios ou sangramento? ");
        respostas[3] = Integer.parseInt(sc.nextLine());
        System.out.print("5) Está em risco potencial de morte? ");
        respostas[4] = Integer.parseInt(sc.nextLine());

        int pontos = triagem.calcularPontuacao(respostas);
        CorPrioridade cor = triagem.classificar(respostas);
        p.setPontuacao(pontos);
        p.setPrioridade(cor);

        gerenciador.adicionarPaciente(p);
        System.out.println("Paciente cadastrado com sucesso!");
        System.out.println(p);
    }

    private static void mostrarFila() {
        List<Paciente> lista = gerenciador.listarFila();
        if (lista.isEmpty()) {
            System.out.println("Nenhum paciente na fila.");
        } else {
            System.out.println("\n--- FILA DE PACIENTES ---");
            for (Paciente p : lista) {
                System.out.println(p);
            }
        }
    }

    private static void atenderProximo() {
        System.out.print("Nome do médico: ");
        String nome = sc.nextLine();
        Medico medico = new Medico(nome);
        Paciente p = gerenciador.atenderProximo(medico);
        if (p == null) System.out.println("Fila vazia!");
        else System.out.println("Paciente " + p.getNome() + " atendido por " + medico);
    }

    private static void mostrarHistorico() {
        List<Atendimento> hist = gerenciador.listarHistorico();
        if (hist.isEmpty()) System.out.println("Nenhum atendimento realizado.");
        else {
            System.out.println("\n--- HISTÓRICO DE ATENDIMENTOS ---");
            for (Atendimento a : hist) System.out.println(a);
        }
    }

    private static void carregarPacientesIniciais() {
        String[] nomes = {"Ana", "Bruno", "Carlos", "Daniela", "Eduardo",
                "Fernanda", "Gustavo", "Helena", "Igor", "Julia"};
        Random r = new Random();
        for (int i = 0; i < 10; i++) {
            Paciente p = new Paciente(proximoId++, nomes[r.nextInt(nomes.length)], LocalDateTime.now());
            int[] respostas = {r.nextInt(2), r.nextInt(2), r.nextInt(2), r.nextInt(2)};
            int pontos = triagem.calcularPontuacao(respostas);
            CorPrioridade cor = triagem.classificar(respostas);
            p.setPontuacao(pontos);
            p.setPrioridade(cor);
            gerenciador.adicionarPaciente(p);
        }
        System.out.println("10 pacientes carregados automaticamente.");
    }
}