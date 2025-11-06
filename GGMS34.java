package GabrielGustavo;

import java.util.Scanner;

public class GGMS34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS34 - Pedir senha até acertar");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int i = 0;
		do {
			System.out.print("Digite a senha correta:");
			i = captura.nextInt();

			if (i == 1111) {
				System.out.println("Acesso liberado!");
			} else if (i != 1111) {
				System.out.println("Senha incorreta! Tente novamente!\n");
			}
		} while (i != 1111);
		captura.close();
	}

}
