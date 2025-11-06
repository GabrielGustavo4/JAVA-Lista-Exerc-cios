package GabrielGustavo;

import java.util.Scanner;

public class GGMS15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS15 - Fatorial de um número");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int i = captura.nextInt();

		int fatorial = 1;

		for (int n = 1; n <= i; n++) {
			fatorial *= n;
			System.out.println("O fatorial de " + i + " é: " + fatorial);

		}
		captura.close();
	}

}
