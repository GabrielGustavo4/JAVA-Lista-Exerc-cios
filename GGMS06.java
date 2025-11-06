package GabrielGustavo;

import java.util.Scanner;

public class GGMS06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS06 - Múltiplo de 3 e/ou 5");
		System.out.println("********************");
		
		Scanner captura = new Scanner(System.in);
		System.out.println("Digite um número: ");
		int i = captura.nextInt();
		
		if (i%3==0 && i%5==0) {
			System.out.println("O número "+i+" é múltiplo de 3 e de 5");
		}else if(i%3==0) {
			System.out.println("O número "+i+" é múltiplo de 3");
		} else if (i%5==0) {
			System.out.println("O número "+i+" é múltiplo de 5");
		}
		captura.close();
	}

}
