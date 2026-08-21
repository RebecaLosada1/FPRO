package hoja7b;

public class Problema5 {

	public static void main(String[] args) {
		char[][] matriz = {
	            {'a', 'b', 'c', 'd', 'e'},
	            {'f', 'g', 'h', 'i', 'j'},
	            {'k', 'l', 'm', 'n', 'o'},
	            {'p', 'q', 'r', 's', 't'},
	            {'u', 'v', 'w', 'x', 'y'}
	        };
		 imprimirDiagonales(matriz);
		
	}
	public static void imprimirDiagonales (char[][]matriz) {
		int filas = matriz.length;
		int columnas = matriz[0].length;
		for(int col=columnas-1; col>=0; col--) {
			int fila = 0;
			int j=col;
			while(fila < matriz.length && j < matriz[0].length) {
				System.out.println(matriz[fila][j]);
				fila++;
				j++;
			}
			System.out.println();
		}
		for(int fila = 1; fila<filas; fila++) {
			int i = fila;
			int j = 0;
			while (i<matriz.length && j <matriz[0].length) {
				System.out.println(matriz[i][j]);
				i++;
				j++;
			}
			System.out.println();
		}
	}

}
