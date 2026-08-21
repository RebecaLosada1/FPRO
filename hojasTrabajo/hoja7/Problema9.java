package hoja7;
import java.util.Scanner;

public class Problema9 {
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Porfavor, inserte la longitud del array: ");
		int longitud = in.nextInt();
		int [] array = new int [longitud];
		for(int i = 0; i<array.length; i++) {
			System.out.println("Porfavor inserte el elemento de la posición " + i + ":");
			array[i]=in.nextInt();
		}
		in.close();
		imprimir(array);
	}
	public static void imprimir (int [] array) {
		for(int i = 0; i < array.length; i++) {
			int tamI = array[i]-'0'+'0';
			while(tamI != 0) {
				System.out.print("*" + " ");
				tamI--;
			}
			System.out.println();
		}
	}
}
