package GabrielGustavo;

import java.util.Scanner;

public class GGMS28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS28 - Soma dos pares entre 1 e 100");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		int contador = 0;
		int somaPares = 0;

		while (contador < 10) {
			System.out.println("Digite o " + (contador + 1) + "º número (Entre 1 e 100): ");
			int i = captura.nextInt();

			if (i % 2 == 0) {

				somaPares += i;
			}
			contador++;
		}
		System.out.println("A soma dos números pares é: " + somaPares);
		captura.close();
	}

}
