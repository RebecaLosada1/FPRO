import java.util.Scanner;

public class Ej2 {
	public static void main (String[] args) {
		Scanner in = new Scanner (System.in);
		System.out.println("Porfavor inserte un número del nivel de la secuencia");
		int nSec = in.nextInt();
		dinosaurio(nSec);
		in.close();
	}
	
	public static void dinosaurio (int nivel) {
		if(nivel == 0) {
			System.out.print(" ");
		}
		else {
			dinosaurio(nivel-1);
			System.out.print(nivel);
			dinosaurio(nivel-1);
		}
	}
}
