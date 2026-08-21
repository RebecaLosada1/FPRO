import java.util.Scanner;
import java.io.*;

public class Ej3 {
	public static void main (String [] args) {
		Scanner in = new Scanner(System.in);
		try{ 
			 PrintWriter es = new PrintWriter (new FileWriter ("/Users/rebecalosadaventureira/eclipse-workspace/cifrado.txt"));
			 System.out.println("Porfavor inserte la cadena a cifrar, todo minusculas del alfabeto latino");
			 String cadena = in.nextLine();
			 System.out.println("Porfavor inserte la clave a cifrar en el intervalo [-65,65]");
			 int clave = in.nextInt();
			 while(clave>65 || clave<-65 || clave==0) {
				 System.out.println("Porfavor inserte la clave a cifrar en el intervalo [-65,65]");
				 clave = in.nextInt();
			 }
			 
			 es.println("clave: " + clave + ", cadena cifrada: " + cifrar(cadena,clave)); 
			 es.close();
		} catch (IOException e) {
			System.out.println("No se ha podido");
		}
		in.close();
	}
	
	public static String cifrar (String cadena, int clave) {
		String cifrada = "";
		for (int i = 0; i < cadena.length(); i++) {
			char c = (char)(cadena.charAt(i)+clave);
			cifrada+=c;
		}
		return cifrada;
	}
}
