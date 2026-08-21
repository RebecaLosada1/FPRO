package yincana;

public class suma100001primos {
	public static void main (String[] args) {
		int[] primos= new int [10000];
		primos [0]=2;
		int count=3;
		int largo=1;
		while(primos[9999]!=0) {
			boolean posiblePrimo = true;
			int count2=0;
			while(primos[count2]!=0) {
				if (posiblePrimo==true && count%primos[count2]==0) {
					posiblePrimo = false;
				}
			}
			if (posiblePrimo==true) {
				primos[largo+1]= count;
				largo++;
			}
		}
		for (int i = 0; i < primos.length; i++) {
		    System.out.println(primos[i]);
		}
		}
	}
		


