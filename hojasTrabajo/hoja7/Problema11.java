package hoja7;
import java.util.Scanner;

public class Problema11 {
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Porfavor, inserte la longitud de ambos arrays: ");
		int long1 = in.nextInt();
		int [] array1 = new int [long1];
		int [] array2 = new int [long1];
		for (int i = 0; i < array1.length; i++) {
		System.out.println("Porfavor, inserte el elemento " + i + " del primer array: ");
				array1[i]=in.nextInt();
			}
		for (int i = 0; i < array2.length; i++) {
			System.out.println("Porfavor, inserte el elemento " + i + " del segundo array: ");
				array2[i]=in.nextInt();
			}
		
		System.out.println("Ambos arrays tienen los mismos elementos: " + mismosElem (array1, array2));
		in.close();
	}
	
	public static boolean mismosElem(int[] array1, int[] array2) {
		boolean mismos = true;
		ordenarElementos(array1);
		ordenarElementos(array2);
		for(int i = 0; i<array1.length; i++) {
			if(array1[i]!=array2[i]) {
				mismos = false;
			}
		}
		return mismos;
	}
	
	public static void ordenarElementos(int[] array) {
		int i;
		for (i=0; i< array.length; i++) {
			int pos = posMin(array, i);
			int aux = array[pos]; 
			array[pos]=array[i]; 
			array[i]= aux;
		}

	}
	public static int posMin(int[] p, int n) {
	    int minPos = n; 
	    for (int i = n + 1; i < p.length; i++) {
	        if (p[i] < p[minPos]) {
	            minPos = i;  
	        }
	    }
	    return minPos;
	}
}
