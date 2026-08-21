package hoja7;
import java.util.Scanner;

public class Problema10 {
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Porfavor, inserte un número positivo: ");
		String numero = in.next();
		char[] vector = vectorDelNum(numero);
		in.close();
		for(int i = 0; i < vector.length; i++) {
			System.out.print(vector[i] + " ");
		}
	}
	public static char[] vectorDelNum(String num) {
		char[] vectorDelNum = new char [num.length()];
		for(int i = 0; i<num.length(); i++) {
			vectorDelNum[i] = num.charAt(i);
		}
		return vectorDelNum;
	}
}
