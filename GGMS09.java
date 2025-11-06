package GabrielGustavo;

import java.util.Scanner;

public class GGMS09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS09 - Ordem crescente(Três números)");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite o primeiro número: ");
		int a = captura.nextInt();
		System.out.println("Digite o segundo número: ");
		int b = captura.nextInt();
		System.out.println("Digite o terceiro número: ");
		int c = captura.nextInt();

		if (a > b) {
			int temp = a;
			a = b;
			b = temp;
		}
		if (b > c) {
			int temp = b;
			b = c;
			c = temp;
		}
		if (a > b) {
			int temp = a;
			a = b;
			b = temp;
		}
		System.out.println("Os números em ordem crescente são: " + a + ", " + b + ", " + c);

		captura.close();
	}
}
