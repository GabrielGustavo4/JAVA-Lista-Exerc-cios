package GabrielGustavo;

import java.util.Scanner;

public class GGMS27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS27 - Quantidade de números ímpares digitados");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		int QtdImp = 0;

		int contador = 0;
		while (contador < 10) {
			System.out.print("Digite o " + (contador + 1) + "º número: ");
			int num = captura.nextInt();

			if (num % 2 != 0) {
				QtdImp++;
			}
			contador++;
		}
		System.out.println("Quantidade de números ímpares: " + QtdImp);
		captura.close();
	}
}
