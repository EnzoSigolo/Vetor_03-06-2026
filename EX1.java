package Vetor;

import java.util.Scanner;

public class EX1 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		String[] nom = new String[5];
		
		for (int i = 0; i < 5; i++) {
			System.out.println("digite o nome:");
			nom[i] = ler.next();
		}
		
		ler.close();
		
		for (int i = 0; i < 5; i++) {
			System.out.println("nome: " + nom[i]);
		}
	}

}
