/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public class ProfessorEfetivo extends Professor {

    public ProfessorEfetivo(String nome, String matriculaFuncional, double salario) {
        super(nome, matriculaFuncional, salario);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Professor Efetivo");
    }
}
