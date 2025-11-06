package GabrielGustavo;

import java.util.Scanner;

public class GGMS26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS26 - Número primo com while");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		int num;
		boolean primo = false;

		while (!primo) {
			System.out.println("Digite um número: ");
			num = captura.nextInt();

			if (num <= 1) {
				System.out.println("O número " + num + " não é primo! Tente novamente");
			} else {
				primo = true;
				int divisor = 2;

				while (divisor * divisor <= num) {
					if (num % divisor == 0) {
						primo = false;
						break;
					}
					divisor++;
				}

				if (primo) {
					System.out.println("O número " + num + " é primo");
				} else {
					System.out.println("O número " + num + " não é primo, Tente novamente");
				}
			}

		}
		System.out.println("Encerrando programa...");
		captura.close();

	}

}
