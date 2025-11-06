package GabrielGustavo;

import java.util.Scanner;

public class GGMS02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS02 -  Par ou ímpar");
		System.out.println("********************");

		System.out.print("Digite um número: ");
		Scanner captura = new Scanner(System.in);
		int nr = captura.nextInt();

		if (nr % 2 == 0) {
			System.out.println("O número " + nr + " é par");
		} else {
			System.out.println("O número " + nr + " é ímpar");
		}
		captura.close();
	}
}