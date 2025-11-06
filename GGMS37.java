package GabrielGustavo;

import java.util.Scanner;

public class GGMS37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS37 - Soma até o número ser múltiplo de 10");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int i = 0;
		int soma = 0;

		do {
			System.out.println("Digite um número: ");
			i = captura.nextInt();
			soma += i;
		} while (i % 10 != 0);
		System.out.println("A soma final é: " + soma);
		
		
		
		captura.close();
	}

}
