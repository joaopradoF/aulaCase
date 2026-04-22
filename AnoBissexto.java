package switchCase;

import java.util.Scanner;

public class AnoBissexto {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int ano;
		
		System.out.println("Verificador de ano bissexto:");
		System.out.println("Digite o ano");
		ano = ler.nextInt();
		
		if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
		    System.out.println("Bissexto");
		} else {
		    System.out.println("Não bissexto");
		}
		
		ler.close();
	}
}
