/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public abstract class Aluno {

    private String nome;
    private String matricula;
    private double nota;

    public Aluno(String nome, String matricula, double nota) {
        this.nome = (nome == null || nome.trim().isEmpty()) ? "Nome não informado" : nome;
        this.matricula = matricula;
        this.nota = (nota >= 0 && nota <= 10) ? nota : 0;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        }
    }

    public void ajustarNota(double novaNota) {
        setNota(novaNota);
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota: " + nota);
    }

    public abstract boolean verificarAprovacao();
}
