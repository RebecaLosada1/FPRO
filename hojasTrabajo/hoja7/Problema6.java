package hoja7;
import java.util.Scanner;

public class Problema6 {
	public static void main (String[] args) {
	        Scanner in = new Scanner(System.in);
	        
	        // Leer el tamaño del conjunto
	        System.out.print("Ingrese el valor de n: ");
	        int n = in.nextInt();
	        
	        // Inicializar los conjuntos como vectores de booleanos
	        boolean[] conjunto1 = new boolean[n];
	        boolean[] conjunto2 = new boolean[n];
	        
	        // Llenar el primer conjunto
	        System.out.println("Ingrese los elementos del conjunto 1:");
	        leerConjunto(conjunto1, in);
	        
	        // Llenar el segundo conjunto
	        System.out.println("Ingrese los elementos del conjunto 2:");
	        leerConjunto(conjunto2, in);
	        
	        // Calcular la intersección
	        boolean[] interseccion = calcularInterseccion(conjunto1, conjunto2);
	        // Calcular la unión
	        boolean[] union = calcularUnion(conjunto1, conjunto2);
	        
	        // Mostrar los resultados
	        System.out.println("Intersección:");
	        mostrarConjunto(interseccion);
	        
	        System.out.println("Unión:");
	        mostrarConjunto(union);
	        
	        in.close();
	    }
	    
	    // Método para leer los elementos de un conjunto
	    public static void leerConjunto(boolean[] conjunto, Scanner in) {
	        for (int i = 0; i < conjunto.length; i++) {
	            System.out.print("¿Está el número " + (i + 1) + " en el conjunto? (true/false): ");
	            conjunto[i] = in.nextBoolean();
	        }
	    }
	    
	    // Método para calcular la intersección de dos conjuntos
	    public static boolean[] calcularInterseccion(boolean[] conjunto1, boolean[] conjunto2) {
	        boolean[] interseccion = new boolean[conjunto1.length];
	        for (int i = 0; i < conjunto1.length; i++) {
	            if (conjunto1[i] && conjunto2[i]) {
	                interseccion[i] = true;
	            }
	        }
	        return interseccion;
	    }
	    
	    // Método para calcular la unión de dos conjuntos
	    public static boolean[] calcularUnion(boolean[] conjunto1, boolean[] conjunto2) {
	        boolean[] union = new boolean[conjunto1.length];
	        for (int i = 0; i < conjunto1.length; i++) {
	            if (conjunto1[i] || conjunto2[i]) {
	                union[i] = true;
	            }
	        }
	        return union;
	    }
	    
	    // Método para mostrar un conjunto
	    public static void mostrarConjunto(boolean[] conjunto) {
	        for (int i = 0; i < conjunto.length; i++) {
	            if (conjunto[i]) {
	                System.out.print((i + 1) + " ");
	            }
	        }
	        System.out.println();
	    }
	}
	

