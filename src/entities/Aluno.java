package entities;

import java.util.ArrayList;
import java.util.List;

public class Aluno {

    private String nome;
    private String matricula;
    private String curso;
    private List<Double> notas = new ArrayList<>();

    public Aluno(String nome, String matricula, String curso) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula não pode ser vazia");
        }

        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
    }

    // adicionar nota
    public Boolean adicionarNota(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10");
        }
        notas.add(nota);
        return true;
    }

    // calcular média
    public double calcularMedia() {
        if (notas.isEmpty()) {
            return 0.0;
        }

        double soma = 0;
        for (double n : notas) {
            soma += n;
        }

        return soma / notas.size();
    }

    // verificar aprovação
    public boolean estaAprovado() {
        return calcularMedia() >= 7.0;
    }

    // quantidade de notas
    public int getQuantidadeNotas() {
        return notas.size();
    }

    // getters simples
    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }
}