package hoja2;
import java.util.Scanner;

public class Problema5 {
/*Escribir un programa Java que calcule el valor de la suma de dos ángulos expresados como 3 enteros 
 * que representan grados, minutos y segundos,expresada de la misma manera (los grados en [0, 360))*/

public static void calculadoraGrados (int grados1, int minutos1, int segundos1, int grados2, int minutos2, int segundos2) {
	
	int segundosResultado = segundos1 + segundos2;
	
	int minutosExtra = segundosResultado / 60;
    segundosResultado = segundosResultado % 60;
    
    int minutosResultado = minutos1 + minutos2 + minutosExtra;
    
    int gradosExtra = minutosResultado / 60;
    minutosResultado = minutosResultado % 60;
	
    int gradosResultado = grados1 + grados2 + gradosExtra;
    gradosResultado = gradosResultado % 360;
    
    System.out.println("La suma de los ángulos es:");
    System.out.println("Grados: " + gradosResultado);
    System.out.println("Minutos: " + minutosResultado);
    System.out.println("Segundos: " + segundosResultado);
}

	public static void main (String[] args) {
		int grados1;
		int minutos1;
		int segundos1;
		int grados2;
		int minutos2;
		int segundos2;
		
		Scanner in = new Scanner(System.in);
		System.out.println("Porfavor inserte primero los grados del primer ángulo ");
		grados1 = in.nextInt();
		System.out.println("Porfavor inserte primero los minutos del primer ángulo ");
		minutos1= in.nextInt();
		System.out.println("Porfavor inserte primero los segundos del primer ángulo ");
		segundos1= in.nextInt();
		System.out.println("Porfavor inserte primero los grados del segundo ángulo ");
		grados2= in.nextInt();
		System.out.println("Porfavor inserte primero los minutos del segundo ángulo ");
		minutos2= in.nextInt();
		System.out.println("Porfavor inserte primero los segundos del segundo ángulo ");
		segundos2= in.nextInt();
		
		calculadoraGrados(grados1, minutos1, segundos1, grados2, minutos2, segundos2);
		
		in.close();
		
		}
	}
