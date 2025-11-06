package GabrielGustavo;

import java.util.Scanner;

public class GGMS39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS39 - Validar número de 1 a 5");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int i = 0;

		do {
			System.out.print("Digite um número: ");
			i = captura.nextInt();

			if (i <= 0 || i >= 6) {
				System.out.println("\nNúmero inválido! Tente novamente");
			}
		} while (i < 1 || i > 5);
		System.out.println("Encerrando programa...");
		captura.close();
	}

}
