/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public class AlunoPosGraduacao extends Aluno {

    public AlunoPosGraduacao(String nome, String matricula, double nota) {
        super(nome, matricula, nota);
    }

    @Override
    public boolean verificarAprovacao() {
        return getNota() >= 6;
    }

    public void publicarArtigo() {
        System.out.println(getNome() + " publicou um artigo acadêmico.");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Pós-graduação");
        System.out.println("Situação: " + (verificarAprovacao() ? "Aprovado" : "Reprovado"));
    }
}
