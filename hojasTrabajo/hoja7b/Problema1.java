package hoja7b;
import java.util.Scanner;

public class Problema1 {
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		int[][] discos = {{1770, 1593},  {2220, 1332},{2340, 1100}};
		boolean ejecutando = true;
		  while (ejecutando) {
	            System.out.print("Introduce el número de referencia del fichero (0 para mostrar ocupación, negativo para salir): ");
	            int referencia = scanner.nextInt();

	            if (referencia >= 0) {
	                if (referencia == 0) {
	                    System.out.println("Estado actual de los discos:");
	                    for (int i = 0; i < discos.length; i++) {
	                        int capacidad = discos[i][0];
	                        int ocupacion = discos[i][1];
	                        double porcentaje = (ocupacion * 100.0) / capacidad;
	                        System.out.println("Disco " + (i+1) + ": " + ocupacion + " cilindros ocupados;" + " (" + porcentaje + "% de ocupación)");	                    }
	                } else {
	                    System.out.print("Introduce el espacio que ocupa el fichero (en pistas): ");
	                    int espacioPistas = scanner.nextInt();

	                    int espacioCilindros = (int) Math.ceil(espacioPistas / 15.0);

	                    int discoElegido = -1;
	                    int menorOcupacion = Integer.MAX_VALUE;

	                    for (int i = 0; i < discos.length; i++) {
	                        int capacidad = discos[i][0];
	                        int ocupacion = discos[i][1];

	                        if (ocupacion + espacioCilindros <= capacidad && ocupacion < menorOcupacion) {
	                            discoElegido = i;
	                            menorOcupacion = ocupacion;
	                        }
	                    }

	                    if (discoElegido != -1) {
	                        discos[discoElegido][1] += espacioCilindros;
	                        System.out.printf("El fichero se almacenó en el Disco %d%n", discoElegido + 1);
	                    } else {
	                        System.out.println("No hay suficiente espacio en ningún disco para almacenar este fichero.");
	                    }
	                }
	            } 
	            else {
	                ejecutando = false;
	            }
	        }
		    scanner.close();
	        System.out.println("Programa terminado.");
	}
}
