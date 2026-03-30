/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemaunifsa;

/**
 *
 * @author joaop
 */
public class SistemaUNIFSA {

    public static void main(String[] args) {
        
        AlunoGraduacao aluno1 = new AlunoGraduacao("João Pedro Xavier", "2024001", 8.5);
        AlunoGraduacao aluno2 = new AlunoGraduacao("Emanuel", "2024002", 5.0);
        AlunoPosGraduacao aluno3 = new AlunoPosGraduacao("Rainan", "2024003", 6.5);
 
        System.out.println("DADOS DOS ALUNOS:");
        aluno1.exibirDados();
        System.out.println();
        aluno2.exibirDados();
        System.out.println();
        aluno3.exibirDados();
        System.out.println();
 
        aluno3.publicarArtigo();
        System.out.println();
 
        System.out.println("AJUSTE DE NOTA:");
        aluno2.ajustarNota(7.0);
        System.out.println("Nova nota de Emanuel: " + aluno2.getNota());
        aluno2.ajustarNota(-1);
        System.out.println("Nota após tentativa inválida: " + aluno2.getNota());
        System.out.println();
 
        ProfessorEfetivo prof1 = new ProfessorEfetivo("Dr. Marcos", "FUNC001", 5000.0);
        ProfessorTemporario prof2 = new ProfessorTemporario("Profa. Beatriz", "FUNC002", 3000.0, 12);
 
        System.out.println("DADOS DOS PROFESSORES:");
        prof1.exibirDados();
        System.out.println();
        prof2.exibirDados();
        System.out.println();
 
        prof1.aumentarSalario(500);
        System.out.println("Salário do Dr. Marcos após aumento: R$ " + prof1.getSalario());
 
        prof2.encerrarContrato();
        prof2.aumentarSalario(300);
        System.out.println();
 
        Disciplina disciplina = new Disciplina("Programação Orientada a Objetos", prof1);
        disciplina.adicionarAluno(aluno1);
        disciplina.adicionarAluno(aluno2);
        disciplina.adicionarAluno(aluno3);
        disciplina.adicionarAluno(aluno1);
 
        System.out.println("DISCIPLINA:");
        disciplina.listarAlunos();
    }
}