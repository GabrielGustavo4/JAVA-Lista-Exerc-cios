package GabrielGustavo;

public class GGMS13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************");
		System.out.println("* Aluno: Gabriel Gustavo Melo dos Santos - RA: 0023968");
		System.out.println("* Classe: GGMS13 - Soma dos 100 primeiros números naturais");
		System.out.println("********************");

		int soma = 0;
		for (int n = 1; n <= 100; n++) {
			soma += n;
		}
		System.out.println("Soma final de 1 a 100: " + soma);
	}

}
