package hoja7;

import java.util.Scanner;

public class Problema7 {
	public static void main (String [] args) {
		Scanner in = new Scanner (System.in);
		int[] vector = {1, 3, 5, 7, 9}; 
        int tamañoMaximo = 10; 
        int tamañoActual = vector.length;
        System.out.println("Porfavor, inserte un número:");
        int num = in.nextInt();
        if(buscarNum(vector, tamañoActual, num)!=-1) {
        	System.out.println("El número: "+ num + " está en el vector, y ocupa la posición: "+ buscarNum(vector, tamañoActual, num));
        }
        else {
        	if(tamañoActual>=tamañoMaximo) {
        		System.out.println("El vector está lleno y no se puede insertar el número.");
        	}
        	else {
        		System.out.println("El número no está en el vector, insertando...");
        		insertarNumEnVec(vector, tamañoActual, tamañoMaximo, num);
        		tamañoActual++;
        		System.out.println("El número ya está insertado en el vector.");
        	}
        }
        for(int i = 0; i<vector.length; i++) {
        	System.out.println(vector[i]);
        }
        
        
        
		in.close();
		
	}
	public static int buscarNum (int [] array, int tamañoActual, int num) {
		int esta = -1;
		for(int i = 0; i<tamañoActual; i++) {
			if(num==array[i]) {
				esta = i;
			}
		}
		
		return esta;
	}
	 
	public static int[] insertarNumEnVec(int[] array, int tamañoActual, int tamañoMax, int num) {
       int [] array1 = new int [tamañoMax];
       for(int i =0; i<array1.length; i++) {
    	   for (int j = 0; j<array.length; j++) {
    		   array1[i]=array[j];
    	   }
       }
       int i = tamañoMax-tamañoActual;
       
       // Desplazamos los elementos mayores a la derecha
       while (i >= 0 && array1[i] > num) {
           array1[i + 1] = array1[i]; // Desplazamos el elemento
           i--;
       }
       
       // Insertamos el número en la posición correcta
       array1[i + 1] = num;
       return array1;
    }
	
}

