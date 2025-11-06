package GabrielGustavo;

import java.util.Scanner;

public class GGMS07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS07 - Triângulo válido");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);
		System.out.println("Informe o primeiro lado: ");
		int a = captura.nextInt();
		System.out.println("Informe o segundo lado: ");
		int b = captura.nextInt();
		System.out.println("Informe o terceiro lado: ");
		int c = captura.nextInt();

		if (a + b > c && a + c > b && b + c > a) {
			System.out.println("Triângulo válido!");
		} else {
			System.out.println("Triângulo inválido!");
		}
		captura.close();
	}

}
