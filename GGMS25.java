package GabrielGustavo;

import java.util.Scanner;

public class GGMS25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS25 - Tabuada com while");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite um número para ver a tabuada: ");
		int i = captura.nextInt();
		int n = 0;

		while (n < 10) {
			n++;
			System.out.println(i + " x " + n + " = " + (i * n));
		}
		captura.close();
	}

}
