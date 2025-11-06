package GabrielGustavo;

import java.util.Scanner;

public class GGMS24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS24 - Verificar se um número é positivo");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int i = captura.nextInt();

		while (i < 0) {
			System.out.print("Digite um número: ");
			i = captura.nextInt();
		}
		if (i > 0) {
			System.out.println("O número " + i + " é positivo");
			System.out.println("Encerrando programa...");
		} else if (i == 0) {
			System.out.println("O número é zero");
		}
		captura.close();

	}

}
