package GabrielGustavo;

import java.util.Scanner;

public class GGMS04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS04 - Pode votar?");
		System.out.println("********************");

		System.out.print("Quantos anos você tem? ");
		Scanner captura = new Scanner(System.in);
		int i = captura.nextInt();

		if (i >= 16) {
			System.out.println("Parabéns! Você pode votar!!");
		} else {
			System.out.println("Infelizmente você ainda não pode votar!");
		}
		captura.close();
	}
}