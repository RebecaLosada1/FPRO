import java.util.Scanner;

public class Ej1 {
	
	public static void main (String[] args) {
		Scanner in = new Scanner (System.in);
		
		String [][] matriz = new String [4][4];
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j< matriz[0].length; j++) {
				System.out.printf("Porfavor inserte la posición de la fila %d y columna %d: ", i,j);
				matriz[i][j] = in.next();
			}
		}
		System.out.println("porfavor inserte un numero de columna");
		int columna = in.nextInt();
		
		imprimirMatriz(matriz);
		
		if(hayEnColumna(matriz, columna)) {
			System.out.println("hay");
		} else {
			System.out.println("no");
		}
		
		in.close();
	}
	
	public static void imprimirMatriz(String matriz [][]) {
    	for (int i = 0; i<matriz.length; i++) {
    		for(int j = 0; j<matriz[0].length; j++) {
    			System.out.print(matriz[i][j]);
    		}
    		System.out.println();
    	}
    }
	
	public static boolean tresXoO (String [] vector) {
		int contX = 0;
		int contO = 0;
		boolean hayTres = false;
			for (int i = 0; i < vector.length; i++) {
				
				if (vector[i].equals("x")) {
					contX++;
					contO = 0;
				}
				else if (vector[i].equals("o")) {
					contO++;
					contX = 0;
				}
				else {
					contX = 0; contO = 0;
				}
				if (contX >= 3 || contO >= 3) {
					hayTres = true;
				}
				
		}
		return hayTres;
	}
	
	public static boolean hayEnFila (String [][] matriz, int n ) {
		return tresXoO(matriz[n]);
	}
	public static boolean hayEnColumna (String [][] matriz, int n) {
		String vector[] = new String [matriz.length];
		for (int i = 0; i < matriz[0].length; i++) {
			vector [i] = matriz[i][n];
		} 
		return tresXoO(vector);
	}
}
