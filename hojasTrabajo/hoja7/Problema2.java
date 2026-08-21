package hoja7;

import java.util.Scanner;

public class Problema2 {
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Porfavor, inserte la longitud del vector: ");
		int longitud = in.nextInt();
		double [] vector = new double [longitud];
		for(int i = 0; i<vector.length; i++) {
			System.out.println("Porfavor introduce el elemento de la posición "+ i + ":");
			vector[i]= in.nextDouble();
		}
		normalizar(vector);
		for(int i = 0; i<vector.length; i++) {
			System.out.print(vector[i] + " ");
		}
		in.close();
	}
	public static void normalizar(double [] vector) {
		double maxValor= vector[0];
		for(int i = 0; i < vector.length; i++) {
			if(vector[i]>maxValor) {
				maxValor= vector[i];
			}
		}
		double modulo = maxValor;
		for(int i = 0; i<vector.length; i++) {
			vector[i] /= modulo;
		}
	}
}
