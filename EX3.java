package Vetor;

import java.util.Scanner;

public class EX3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int[] A = new int[5];
		int[] B = new int[5];
		int[] C = new int[5];

		for (int i = 0; i < 5; i++) {
			System.out.println("informe o valor (A" + (i+1) + "): ");
			A[i] = ler.nextInt();
		}
		
		System.out.println("próximos valores");
		
		for (int i = 0; i < 5; i++) {
			System.out.println("informe o valor (B" + (i+1) + "): ");
			B[i] = ler.nextInt();
		}
		
		ler.close();
		
		for (int i = 0; i < 5; i++) {
			C[i] = A[i] + B[i];
		}
		for (int i = 0; i < 5; i++) {
			System.out.println("Valor A: " + A[i] + " / " + "Valor B: " + B[i] + " / " + "soma " + (i+1) + ": " + C[i]);
		}
	}
}
