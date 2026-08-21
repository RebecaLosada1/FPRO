package hoja2;
import java.util.Scanner;

public class Problema7 {
	/*Escribir un programa que calcule la diferencia entre las expresiones Java a*b/c y a*(b/c)
	 siendo a, b y c entradas de tipo entero*/

	public static void diferencia (int a, int b, int c) {
		int x=a*b/c;
		int y=a*(b/c);
		
		System.out.println(x-y);
	}
	public static void main (String[]args) {
		Scanner in = new Scanner(System.in);
		int a;
		int b;
		int c;
		System.out.println("Inserte porfavor un número entero.");
		a = in.nextInt();
		System.out.println("Inserte porfavor un número entero.");
		b = in.nextInt();
		System.out.println("Inserte porfavor un número entero.");
		c = in.nextInt();
		
		diferencia(a,b,c);
		
			in.close();	
	}
}
