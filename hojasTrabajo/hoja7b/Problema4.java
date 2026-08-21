package hoja7b;

public class Problema4 {
	public static void main (String [] args) {
		double matriz [][] = {{2,5,8},{3,9,6},{7,5,0},{8,5,2}};
		double[] mediasFilas = mediaAritFilas(matriz);
        double[] mediasColumnas = mediaAritColumnas(matriz);
        
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[0].length; j++) {
				double mediaDeMedias = (mediasFilas[i] + mediasColumnas[j]) / 2;
				System.out.print(matriz[i][j]-mediaDeMedias + " ");
			}
			System.out.println();
		}
	}
	
	public static double [] mediaAritFilas(double[][] n) {
		double [] mediaFil = new double [n.length];
		for(int i = 0; i<n.length; i++) {
			double suma = 0;
			for(int j = 0; j<n[0].length; j++) {
				suma += n[i][j];
			}
			mediaFil[i]=suma/n[0].length;
		}
		return mediaFil;
	}
	public static double [] mediaAritColumnas(double [][] m) {
		double [] mediaCol = new double [m[0].length];
		for(int j=0; j<m[0].length; j++) {
			double suma = 0;
			for(int i = 0; i<m.length; i++) {
				suma += m[i][j];
			}
			mediaCol[j] = suma/m.length;
		}
		return mediaCol;
	}
}
