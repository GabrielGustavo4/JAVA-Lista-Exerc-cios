package GabrielGustavo;

import java.util.Scanner;

public class GGMS12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS12 - Tabuada de um número");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int i = captura.nextInt();

		for (int n = 1; n <= 10; n++) {
			System.out.println(i + " x " + n + " = " + (i * n));
		}
		captura.close();
	}

}
