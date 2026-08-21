package hoja7b;

public class Problema3 {
	public static void main (String [] args) {
		double [][] matriz =  {
			    {1, 2, 3},
			    {4, 5, 6},
			    {7, 8, 9}
			};;
		
		double [] mediasArit = new double [matriz[0].length];
		for(int j = 0; j<matriz[0].length; j++) {
			double suma = 0;
			for(int i = 0; i<matriz.length; i++) {
				suma += matriz[i][j];
			}
			mediasArit[j]=suma/matriz.length;
			for(int i = 0; i<matriz.length; i++) {
				matriz[i][j]-=mediasArit[j];
			}
		}
		
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[0].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
	} 
}
