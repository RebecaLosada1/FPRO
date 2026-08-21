package hoja7;

public class Problema5 {
	public static void main (String [] args) {
		comprobarColeccion();
	}
	public static void comprobarColeccion () {
		int cromosTotales = 225;
		int cromosConseguidos = 0;
		int sobresAbiertos = 0;
		
		int [] coleccionCromos = new int [cromosTotales];
		
		while(cromosConseguidos < cromosTotales) {
			for(int i = 0; i < 6; i++) {
			int numeroRandom = (int)(Math.random()*225);
			if (coleccionCromos[numeroRandom]!=1) {
				coleccionCromos[numeroRandom]=1;
				
				cromosConseguidos++;
			}
		}
		
		sobresAbiertos++;
		System.out.println("Sobre " + sobresAbiertos + ": " + cromosConseguidos + "/225 cromos conseguidos");
		}
	}
}

