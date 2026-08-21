package hoja1;

public class Problema9 {
//Escribir un programa Java que muestre en pantalla el cuadrante (1, 2, 3 ó 4) 
//que alcanza el ángulo 68931o (dado en grados).
	public static void main (String[] args) {
		int angulo= 68931;
		int vueltasA= angulo%360;
		int cuadrante= vueltasA/90+1;
		System.out.println("El ángulo "+ angulo +  " está en el cuadrante " + cuadrante);
	}
}
