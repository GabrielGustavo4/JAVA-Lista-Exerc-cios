package GabrielGustavo;

import java.util.Scanner;

public class GGMS38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS38 - Confirmar saída com 's");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int i = 0;
		char opcao='n';

		do {
			System.out.println("\n**********MENU**********");
			System.out.println("Opção 1 - Mostrar uma mensagem ");
			System.out.println("Opção 2 - Confirmar saída ");
			System.out.println();
			System.out.print("Escolha uma opção: ");
			i = captura.nextInt();

			if (i == 1) {
				System.out.println("Você escolheu a mensagem");
			} else if (i == 2) {
				System.out.print("Você realmente deseja sair?('s' para sair ou qualquer outra tecla para continuar): ");
				opcao = captura.next().charAt(0);
			} else {
				System.out.println("Opcçao inválida! Por favor, tente novamente\n");
				opcao = 'n';
			}

		} while (opcao != 's' && opcao != 'S');
		System.out.println("Encerrando programa...");
		captura.close();
	}

}
