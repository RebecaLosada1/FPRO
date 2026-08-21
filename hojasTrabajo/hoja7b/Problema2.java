package hoja7b;

public class Problema2 {

	public static void main(String[] args) {
		double [][] matriz = {{1,2,3,4},  
							  {1,2,3,4}};
		escribirSumas(matriz);

	}
	public static void escribirSumas(double [][] matriz) {
		//suma de cada fila
		int acumulador;
		for(int j = 0; j < matriz[0].length; j++) {
			acumulador = 0;
			for(int i = 0; i < matriz.length; i++) {
				acumulador += matriz[i][j];
			}
			System.out.println("La suma de la columna " + (j+1)+ " es " + acumulador);
		}
	}
}
