/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public class AlunoGraduacao extends Aluno {

    public AlunoGraduacao(String nome, String matricula, double nota) {
        super(nome, matricula, nota);
    }

    @Override
    public boolean verificarAprovacao() {
        return getNota() >= 7;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Graduação");
        System.out.println("Situação: " + (verificarAprovacao() ? "Aprovado" : "Reprovado"));
    }
}
