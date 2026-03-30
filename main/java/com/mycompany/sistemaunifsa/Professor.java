/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public class Professor {

    private String nome;
    private String matriculaFuncional;
    private double salario;

    public Professor(String nome, String matriculaFuncional, double salario) {
        this.nome = nome;
        this.matriculaFuncional = matriculaFuncional;
        this.salario = (salario >= 0) ? salario : 0;
    }

    public String getNome() {
        return nome;
    }

    public String getMatriculaFuncional() {
        return matriculaFuncional;
    }

    public double getSalario() {
        return salario;
    }

    protected void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }

    public void aumentarSalario(double valor) {
        if (valor > 0) {
            this.salario += valor;
        }
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula funcional: " + matriculaFuncional);
        System.out.println("Salário: R$ " + salario);
    }
}
