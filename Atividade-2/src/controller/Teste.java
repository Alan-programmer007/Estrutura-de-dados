package controller;

import model.Aluno;

public class Teste {

	public static void main(String[] args) {
		// Alunos
		Aluno alan = new Aluno("Alan", 7.5);
		Aluno deivid = new Aluno("Deivid", 8.5);
		Aluno mirela = new Aluno("Mirela", 9.5);
		Aluno felipe = new Aluno("Feipe", 10);
		
		Aluno[] alunos = new Aluno[] {
				alan, deivid, mirela, felipe
		};
		
		double maiorMedia = alunos[0].getMedia(), menorMedia = alunos[0].getMedia(), mediaTurma = 0, count = 0;
		
		// View
		for (Aluno aluno : alunos) {
			System.out.println("--------------------------------");
			System.out.println("Aluno: " + aluno.getNome());
			System.out.printf("Média: %.2f%n", aluno.getMedia());
			// Média da turma
			mediaTurma += aluno.getMedia();
			// Maior média da turma
			if (aluno.getMedia() > maiorMedia) {
				maiorMedia = aluno.getMedia();
			}
			// Menor media da turma
			if (aluno.getMedia() < menorMedia) {
				menorMedia = aluno.getMedia();
			}
			count++;
		}
		
		System.out.println("--------------------------------");
		System.out.println("Maior média: " + maiorMedia);
		System.out.println("Menor média: " + menorMedia);
		System.out.printf("Média da turma: %.2f%n", (mediaTurma / count));
	}

}
