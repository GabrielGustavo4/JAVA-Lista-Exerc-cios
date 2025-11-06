package GabrielGustavo;

import java.util.Scanner;

public class GGMS23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS23 - Senha correta");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite a senha correta: ");
		int i = captura.nextInt();

		while (i != (4321)) {
			System.out.println("Senha incorreta! Tente novamente!");
			System.out.print("Digite a senha correta: ");
			i = captura.nextInt();
		}
		System.out.println("Login realizado com sucesso!");
		captura.close();
	}

}
