package GabrielGustavo;

import java.util.Scanner;

public class GGMS32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS32 - Tabuada de um número");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int n = 1;

		System.out.print("Digite um número: ");
		int i = captura.nextInt();
		
		do {	
			System.out.println(i + " x " + n + " = " + (i * n));
			n++;
		} while (n <= 10);
		captura.close();
	}

}
