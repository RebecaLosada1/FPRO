package hoja7;
import java.util.Scanner;
import java.lang.Math;

public class Problema1 {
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
			System.out.print(vector[i]);
			System.out.print(" ");
		}
		in.close();
	}
	public static void normalizar(double [] vector) {
		double suma = 0;
		for(int i = 0; i<vector.length; i++) {
			suma += Math.pow(vector[i],2);
		}
		double modulo = Math.sqrt(suma);
		for(int i = 0; i<vector.length; i++) {
			vector[i] /= modulo;
		}
	}
}
