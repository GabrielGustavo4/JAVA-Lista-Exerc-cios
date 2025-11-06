package GabrielGustavo;

import java.util.Scanner;

public class GGMS40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("******************************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS40 - Ler os números e mostrar o maior(até digitar negativo)");
		System.out.println("******************************");

		Scanner captura = new Scanner(System.in);

		int maior = 0;
		int n=0;
		int num;

		do {
			System.out.print("Digite um número: ");
			num = captura.nextInt();
			n++;

			if (num >= 0 && num > maior) {
				maior = num;
				
			}
		
		} while (num >= 0);
		if (n == 0) {
			System.out.println("Nenhum número postivio foi digitado");
		} else {
			System.out.println("O maior número positivo digitado foi:  " + maior);
		}
		captura.close();
	}

}
