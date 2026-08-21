package hoja4;
import java.util.Scanner;

public class Problema7 {
	public static int suma(int n) {
		int suma=n+invertido(n);
		return suma;
	}
	public static int invertido (int n) {
		int numeroInvertido = 0;
        while (n != 0) {
            int digito = n % 10;
            numeroInvertido = numeroInvertido * 10 + digito;
            n /= 10;
        }
        return numeroInvertido;
	}
	
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Porfavor inserte un número");
		int numero= in.nextInt();
		System.out.println(invertido(numero));
		System.out.println(suma(numero));
		
		in.close();
	}
}
