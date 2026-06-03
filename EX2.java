package Vetor;

import java.util.Scanner;

public class EX2 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int[] val = new int[5];
		int som = 0;
		
		for (int i = 0; i < 5; i++) {
			System.out.println("digite o numero: ");
			val[i] = ler.nextInt();
		}
		
		ler.close();
		
		for (int i = 0; i < 5; i++) {
			som += val[i];
		}
		
		if (som >= 30) {
			System.out.println(som);
		}
	}

}
