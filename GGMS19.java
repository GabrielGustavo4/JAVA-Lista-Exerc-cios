package GabrielGustavo;

import java.util.Scanner;

public class GGMS19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS19 - Verificar se um número é ímpar");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int numero = captura.nextInt();
		int divisores = 0;

		for (int i = 1; i <= numero; i++) {
			if (numero % i == 0) {
				divisores++;
			}
		}
		if (divisores == 2) {
			System.out.println("O número " + numero + " é primo");
		} else {
			System.out.println("O número " + numero + " não é primo");
		}
		captura.close();
	}

}
