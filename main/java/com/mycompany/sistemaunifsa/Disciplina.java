/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
import java.util.ArrayList;
import java.util.List;

public class Disciplina {

    private String nome;
    private Professor professor;
    private List<Aluno> alunos;

    public Disciplina(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
        this.alunos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        if (professor != null) {
            this.professor = professor;
        }
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            return;
        }
        for (Aluno a : alunos) {
            if (a.getMatricula().equals(aluno.getMatricula())) {
                System.out.println("Aluno já cadastrado na disciplina: " + aluno.getNome());
                return;
            }
        }
        alunos.add(aluno);
    }

    public void listarAlunos() {
        System.out.println("Disciplina: " + nome);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Alunos:");
        if (alunos.isEmpty()) {
            System.out.println("  Nenhum aluno cadastrado.");
            return;
        }
        for (Aluno aluno : alunos) {
            System.out.println("  - " + aluno.getNome() + " | Matrícula: " + aluno.getMatricula() + " | Nota: " + aluno.getNota());
        }
    }

    public List<Aluno> getAlunos() {
        return new ArrayList<>(alunos);
    }
}
