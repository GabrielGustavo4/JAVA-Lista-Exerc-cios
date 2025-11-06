package GabrielGustavo;

import java.util.Scanner;

public class GGMS22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS22 - Soma de números até digitar zero");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);

		int soma = 0;
		System.out.print("Digite um número (Digite 0 para encerrar): ");
		int i = captura.nextInt();

		while (i != 0) {
			soma += i;
			System.out.print("Digite outro número (Digite 0 para encerrar): ");
			i = captura.nextInt();
		}
		System.out.println("A soma dos números digitados é: " + soma);
		captura.close();
	}
}
