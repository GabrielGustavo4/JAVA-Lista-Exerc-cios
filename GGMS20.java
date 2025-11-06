package GabrielGustavo;

import java.util.Scanner;

public class GGMS20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS20 -  Números de Fibonacci (n termos)");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite o número de termos de Fibonacci que deseja ver: ");
		int n = captura.nextInt();

		int t1 = 0, t2 = 1;

		if (n >= 1) {
			System.out.println("Sequência de Fibonacci: ");
			System.out.print(t1);
		}
		for (int i = 2; i <= n; i++) {
			System.out.print(", " + t2);
			int proxTerm = t1 + t2;
			t1 = t2;
			t2 = proxTerm;
		}
		
		captura.close();

	}

}
