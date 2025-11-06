package GabrielGustavo;

import java.util.Scanner;

public class GGMS03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS03 - Maior de dois números");
		System.out.println("********************");

		System.out.print("Digite o 1º número: ");
		Scanner captura = new Scanner(System.in);
		int nr = captura.nextInt();
		System.out.print("Digite o 2º número: ");
		int i = captura.nextInt();

		if (nr > i) {
			System.out.println("O maior número é " + nr);
		} else if (i > nr){
			System.out.println("O maior número é " + i);
		} else {
			System.out.println("Os dois números são iguais");
		}
		captura.close();
	}
}