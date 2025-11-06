package GabrielGustavo;

import java.util.Scanner;

public class GGMS10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS10 - Ano bissexto");
		System.out.println("********************");

		Scanner captura = new Scanner(System.in);
		
		System.out.print("Digite um número: ");
		int i = captura.nextInt();
		
		if((i%4==0 && i%100!=0) || (i%400==0)) {
			System.out.println("O ano "+i+" é bissexto");
		} else {
			System.out.println("O ano "+i+" não é bissexto");
		}
		captura.close();
	}

}
