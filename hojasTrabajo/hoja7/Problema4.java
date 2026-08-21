package hoja7;

public class Problema4 {
	    public static int[] sumarNumerosGrandes(int[] num1, int[] num2) {
	        int maxLength = Math.max(num1.length, num2.length) + 1;
	        int[] resultado = new int[maxLength];

	        int acarreo = 0;
	        int i = num1.length - 1;
	        int j = num2.length - 1;
	        int k = resultado.length - 1;

	        while (i >= 0 || j >= 0 || acarreo != 0) {
	            int suma = acarreo;

	            if (i >= 0) {
	                suma += num1[i];
	                i--;
	            }

	            if (j >= 0) {
	                suma += num2[j];
	                j--;
	            }
	            resultado[k] = suma % 10;
	            acarreo = suma / 10; 

	            k--;
	        }
	        if (resultado[0] == 0) {
	            int[] resultadoFinal = new int[resultado.length - 1];
	            System.arraycopy(resultado, 1, resultadoFinal, 0, resultado.length - 1);
	            return resultadoFinal;
	        }

	        return resultado;
	    }
	    public static void imprimirNumero(int[] num) {
	        for (int i = 0; i < num.length; i++) {
	            System.out.print(num[i]);
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        int[] num1 = {1, 2, 3, 4, 5};
	        int[] num2 = {9, 8, 7, 6, 5}; 

	        int[] resultado = sumarNumerosGrandes(num1, num2);
	        System.out.print("Resultado de la suma: ");
	        imprimirNumero(resultado);
	    }
	}
