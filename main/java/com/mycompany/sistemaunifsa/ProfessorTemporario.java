/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public class ProfessorTemporario extends Professor {

    private int duracaoContrato;
    private boolean contratoEncerrado;

    public ProfessorTemporario(String nome, String matriculaFuncional, double salario, int duracaoContrato) {
        super(nome, matriculaFuncional, salario);
        this.duracaoContrato = duracaoContrato;
        this.contratoEncerrado = false;
    }

    public int getDuracaoContrato() {
        return duracaoContrato;
    }

    public boolean isContratoEncerrado() {
        return contratoEncerrado;
    }

    public void encerrarContrato() {
        this.contratoEncerrado = true;
    }

    @Override
    public void aumentarSalario(double valor) {
        if (contratoEncerrado) {
            System.out.println("Aumento não permitido: contrato encerrado.");
            return;
        }
        super.aumentarSalario(valor);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Professor Temporário");
        System.out.println("Duração do contrato: " + duracaoContrato + " meses");
        System.out.println("Contrato encerrado: " + (contratoEncerrado ? "Sim" : "Não"));
    }
}
