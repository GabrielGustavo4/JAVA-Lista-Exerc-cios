package GabrielGustavo;

import java.util.Scanner;

public class GGMS08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS08 - Login simples");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		System.out.print("Digite o nome de usuário: ");
		String n = captura.nextLine();
		System.out.print("Digite a senha: ");
		String i = captura.nextLine();

		if (n.equals("alunoUniceplac") && i.equals("4321")) {
			System.out.println("Login realizado com sucesso!!!");
		} else {
			System.out.println("Usuário e/ou senha incorretos! Tente novamente!");
		}
		captura.close();

	}

}
