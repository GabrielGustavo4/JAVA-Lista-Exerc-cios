package GabrielGustavo;

import java.util.Scanner;

public class GGMS33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS33 - MENU com opção de sair");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int i = 0;

		do {
			System.out.println("**********MENU**********");
			System.out.println("Opção 1 - Mostrar uma mensagem ");
			System.out.println("Opção 2 - Sair ");
			System.out.println();
			System.out.print("Escolha uma opção: ");
			i = captura.nextInt();

			if (i == 1) {
				System.out.println("Você escolheu a mensagem!");
				System.out.println();
			}else if(i!=2) {
				System.out.println("Opção inválida! Por favor, tente novamente!\n");
				
			}
		} while (i != 2);
		if (i == 2) {
			System.out.println("Encerrando programa...");
		}
		captura.close();
	}

}
