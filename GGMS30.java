package GabrielGustavo;

import java.util.Scanner;

public class GGMS30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS30 - MENU até escolher sair");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		int i = 0;
		int tabuada = 0;
		int quadrado = 0;
		
		while (i != 4) {

			System.out.println("**********MENU**********");
			System.out.println("Opção 1 - Mostrar uma mensagem ");
			System.out.println("Opção 2 - Mostrar a tabuada de um número ");
			System.out.println("Opção 3 - Calcular o quadrado de um número ");
			System.out.println("Opção 4 - Encerrar o programa ");
			System.out.println();
			System.out.print("Escolha uma opção: ");
			i=captura.nextInt();

			if (i == 1) {
				System.out.println("Bem-vindo!! Escolha outros números do MENU");
				System.out.println();

			} else if (i == 2) {
				System.out.print("Digite um número para ver a tabuada: ");
				tabuada = captura.nextInt();
				for (int num = 1; num <= 10; num++) {
					System.out.println(tabuada + " x " + num + " = " + (tabuada * num));
				}
				System.out.println();
			} else if (i == 3) {

				System.out.println("Digite um número: ");
				quadrado = captura.nextInt();
				System.out.println("O quadrado de " + quadrado + " é: " + (quadrado * quadrado));
				System.out.println();

			} else if (i == 4) {
				System.out.println("Encerrando programa...");
			} else {
				System.out.println("Número inválido! Por favor, escolha outro número:");
			}

		}
		captura.close();
	}

}
