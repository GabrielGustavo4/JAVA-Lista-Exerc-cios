package GabrielGustavo;

import java.util.Scanner;

public class GGMS01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS01 -  Número positivo ou negativo");
		System.out.println("********************");
		
		System.out.print("Digite um número: ");
		Scanner captura = new Scanner(System.in);
		int nr = captura.nextInt();
		
		if (nr>0) {
		    System.out.println("O número "+nr+" é positivo");
		}else if(nr<0) {
			System.out.println("O número "+nr+" é negativo");
		}else {
			System.out.println("O número "+nr+" é zero");
		}
		captura.close();
	}
  }


