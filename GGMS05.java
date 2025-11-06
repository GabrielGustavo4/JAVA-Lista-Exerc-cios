package GabrielGustavo;

import java.util.Scanner;

public class GGMS05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS05 - Notas e aprovação");
		System.out.println("********************");

		System.out.print("Digite seu nome: ");
		Scanner captura = new Scanner(System.in);
		String nome = captura.nextLine();
		System.out.print("Digite sua nota: ");
		int nota = captura.nextInt();

		if (nota < 0 || nota > 10) {
			System.out.println("Erro: nota inválida! Tente novamente!");
		} else if (nota >= 6) {
			System.out.println("Parabéns " + nome + ", você foi aprovado com nota " + nota);
		} else {
			System.out.println("Que pena " + nome + ", você está reprovado com nota " + nota);
		}
		captura.close();
	}

}
