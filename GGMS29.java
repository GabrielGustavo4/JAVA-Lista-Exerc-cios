package GabrielGustavo;

import java.util.Scanner;

public class GGMS29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS29 - Contar digitos de um número");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite um número positivo: ");
		int i = captura.nextInt();

		if (i <= 0) {
			System.out.println("Por favor! Digite um número positivo: ");
		} else {
			int contador = 0;

			while (i > 0) {
				i = i / 10;
				contador++;
			}
			System.out.println("O número tem " + contador + " digitos");
		}
		captura.close();
	}

}
