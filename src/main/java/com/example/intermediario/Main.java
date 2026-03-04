package com.example.intermediario;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Ninja naruto = new Ninja();
		naruto.nome = "naruto";
		naruto.missao = "missão 1";
		naruto.nivelDificuldade = "Fácil";
		naruto.statusMissao = "Status da missão 1";
		naruto.idade = 18;

		int escolha = 0;

		Uchiha sasuke = new Uchiha();
		sasuke.nome = "Sasuke";
		sasuke.missao = "missão 2";
		sasuke.nivelDificuldade = "Difícil";
		sasuke.statusMissao = "Status da missão 2";
		sasuke.habilidadeEspecial = "Habilidade Especial";
		sasuke.idade = 18;

		String informacoesNaruto = naruto.mostrarInformacoes();
		String habilidadeEspecial = sasuke.mostrarHabilidadeEspecial();
		String informacoesSasuke = sasuke.mostrarInformacoes();

		while(escolha != 3) {
			System.out.println("Tabela de Ninjas atualizada");
			System.out.println("1 - Exibir informacões dos ninjas");
			System.out.println("2 - Atualizar Habilidade Especial do Ninja");
			System.out.println("3 - Sair");
			escolha = scanner.nextInt();
			if (escolha == 1) {
				System.out.println(informacoesNaruto);
				System.out.println(informacoesSasuke);
			} else if (escolha == 2) {
				System.out.println("Qual vai ser a habilidade especial do " + sasuke.nome + "?");
				scanner.nextLine();
				sasuke.habilidadeEspecial = scanner.nextLine();
				System.out.println(sasuke.mostrarHabilidadeEspecial());
			} else if (escolha == 3) {
				System.out.println("Fechando o programa...");
				break;
			} else {
				System.out.println("Escolha um número válido");
				escolha = 0;
			}
		}

		scanner.close();
	}

}
