package GabrielGustavo;

import java.util.Scanner;

public class GGMS35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS35 - Número positivo obrigatório");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int i = 0;

		System.out.print("Para encerrar, digite um número positivo: ");
		i = captura.nextInt();

		do {
			if (i < 0) {
				System.out.print("Número negativo, digite um número positivo para encerrar: ");
				i = captura.nextInt();
			} else if (i == 0) {
				System.out.print("O número é zero, digite um número positivo para encerrar: ");
				i = captura.nextInt();
			}
		} while (i <= 0);
		System.out.println("Encerrando o programa...");
		captura.close();
	}

}
