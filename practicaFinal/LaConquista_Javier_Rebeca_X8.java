import java.io.*;
import java.util.Date;
import java.util.Scanner;

public class LaConquista_Javier_Rebeca_X8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            continuar = inicio(in);
        } 
        in.close();

    }

    public static boolean inicio(Scanner in) {

        boolean continuar = true;

        System.out.println("Bienvenido a ¡La Conquista!\n"
                + "- - - - - - - - - - - - - -\n1. Nuevo juego\n2. Cargar partida\n3. Ver Resultados\n4. Salir\n- - - - - - - - - - - - - -\nElige una opción: ");
        String x = in.next();

        switch (x) {
            case "1":
                nuevaPartida(in);
                break;
            case "2":
                cargarPartida(in);
                break;
            case "3":
                int npartidas = 0;
                String[] aux;
                try (Scanner sc = new Scanner(new File("resultados.txt"))) {
                    while (sc.hasNextLine()) {
                        sc.nextLine();
                        npartidas++;
                    }

                } catch (FileNotFoundException e) {
                    System.out.println();

                }

                aux = new String[npartidas];

                try (Scanner sc = new Scanner(new File("resultados.txt"))) {
                    int i = 0;
                    while (sc.hasNextLine()) {
                        aux[i] = sc.nextLine();
                        i++;
                    }
                } catch (FileNotFoundException e) {
                    System.out.println("El archivo de resultados no existe.");
                    continuar = volverMenu(in);
                }

                for (int i = aux.length - 1; i >= 0; i--) {
                    System.out.println(aux[i]);
                }

                break;

            case "4":

                System.out.println("Programa terminado");
                continuar = false;

                break;
            default:
                System.out.println("Opción no valida.");
                System.out.println();
                System.out.println();

        }


        return continuar;

    }

    public static void nuevaPartida(Scanner in) {
        boolean seguir = true;
        int filas = 0;
        int columnas = 0;
        String tamano;

        do {
            System.out.println("Porfavor, inserte el tamaño del tablero (formato AxB), (máximo 5x5)");
            tamano = in.next();

            if (tamano.length() == 3) {
                filas = tamano.charAt(0) - '0';
                columnas = tamano.charAt(2) - '0';
            }

            if (filas > 5 || filas < 1 || columnas > 5 || columnas < 1
                    || (tamano.charAt(1) != 'x' && tamano.charAt(1) != 'X') || tamano.length() != 3) {
                System.out.println("Formato o tamaño erróneo, inténtelo de nuevo");
            }
        } while (filas > 5 || filas < 1 || columnas > 5 || columnas < 1
                || (tamano.charAt(1) != 'x' && tamano.charAt(1) != 'X') || tamano.length() != 3);

        int tamFilas = filas * 2 + 1;
        int tamColumnas = columnas * 2 + 1;

        char letra = 'A';
        String[][] tablero = new String[tamFilas][tamColumnas];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (i % 2 == 0) {
                    if (j % 2 == 0) {
                        tablero[i][j] = "•";
                    } else {
                        tablero[i][j] = " " + letra + " ";
                        letra = obtenerLetra(letra);
                    }
                } else {
                    if (j % 2 == 0) {
                        tablero[i][j] = letra + " ";
                        letra = obtenerLetra(letra);
                    } else {
                        tablero[i][j] = "  ";
                    }
                }
            }
        }
        imprimirMatriz(tablero);
        int numeroCaracteres = (filas + 1) * columnas + (columnas + 1) * filas;

        int jugador = selecionarJugador();
        for (int h = 0; h < numeroCaracteres && seguir; h++) {
            char caracter;

            do {
                System.out.println("[Jugador " + jugador + "] " + "Proximo palito (** para guardar)");
                System.out.println(
                        "Porfavor, introduzca uno de los caracteres que aparecen en la matriz para hacer una raya: ");
                String input = in.next();

                caracter = input.charAt(0);

                if (!comprobarInput(caracter, tablero) && !input.equals("**")) {
                    imprimirMatriz(tablero);
                } else if (input.equals("**")) {
                    seguir = false;
                    guardarMatriz(jugador, tamFilas, tamColumnas, tablero);
                    System.out.println("¡Partida guardada!");

                }
            } while (!comprobarInput(caracter, tablero) && seguir);
            if (seguir) {
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero[0].length; j++) {
                        if (j % 2 == 0) {
                            if (caracter == tablero[i][j].charAt(0)) {
                                tablero[i][j] = "| ";
                            }
                        } else {
                            if (caracter == tablero[i][j].charAt(1)) {
                                tablero[i][j] = "---";
                            }
                        }
                    }
                }
                imprimirMatriz(tablero);
                if (!verificarCuadrado(tablero, jugador)) {
                    jugador = (jugador == 1) ? 2 : 1;

                }
            }

        }
        if (seguir) {
            System.out.println(imprimirResultado(tablero));
            int punt1 = (imprimirResultado(tablero)).charAt(30) - '0';
            int punt2 = (imprimirResultado(tablero)).charAt(53) - '0';
            guardarResultados(punt1, punt2, tablero);
            guardarMatriz(jugador, tamFilas, tamColumnas, tablero);
            jugarOtraVez(in);
        }

    }

    public static void cargarPartida(Scanner in) {

        String[][] tablero = null;
        int jugador = 0;
        int filas = 0;
        int columnas = 0;
        try {
            Scanner fr = new Scanner(new FileReader("matriz.txt"));

            if (fr.hasNextInt()) {
                jugador = fr.nextInt();
            }

            if (fr.hasNextInt()) {
                filas = fr.nextInt();
            }

            if (fr.hasNextInt()) {
                columnas = fr.nextInt();
            }
            tablero = new String[filas][columnas];
            fr.nextLine();

            while (fr.hasNextLine()) {

                for (int i = 0; i < filas; i++) {
                    for (int j = 0; j < columnas; j++) {
                        tablero[i][j] = fr.nextLine();
                    }
                }
            }

            fr.close();
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el fichero");
            return;
        }
        imprimirMatriz(tablero);
        continuarPartida(jugador, filas, columnas, tablero, in);

    }

    public static void continuarPartida(int jugador, int filas, int columnas, String[][] tablero, Scanner in) {
        boolean seguir = true;
        int filasT = (filas - 1) / 2;
        int columnasT = (columnas - 1) / 2;
        int numeroCaracteres = (filasT + 1) * columnasT + (columnasT + 1) * filasT;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j].equals("---") || tablero[i][j].equals("| ")) {
                    numeroCaracteres--;
                }
            }
        }
        for (int h = 0; h < numeroCaracteres && seguir; h++) {
            char caracter;

            do {
                System.out.println("[Jugador " + jugador + "] " + "Proximo palito (** para guardar)");
                System.out.println(
                        "Porfavor, introduzca uno de los caracteres que aparecen en la matriz para hacer una raya: ");
                String input = in.next();

                caracter = input.charAt(0);

                if (!comprobarInput(caracter, tablero) && !input.equals("**")) {
                    imprimirMatriz(tablero);
                } else if (input.equals("**")) {
                    seguir = false;
                    guardarMatriz(jugador, filas, columnas, tablero);
                    System.out.println("¡Partida guardada!");

                }
            } while (!comprobarInput(caracter, tablero) && seguir);
            if (seguir){
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero[0].length; j++) {
                        if (j % 2 == 0) {
                            if (caracter == tablero[i][j].charAt(0)) {
                                tablero[i][j] = "| ";
                            }
                        } else {
                            if (caracter == tablero[i][j].charAt(1)) {
                                tablero[i][j] = "---";
                            }
                        }
                    }
                }
                imprimirMatriz(tablero);
                if (!verificarCuadrado(tablero, jugador)) {
                    jugador = (jugador == 1) ? 2 : 1;

                }
            }

        }
        if (seguir){
            System.out.println(imprimirResultado(tablero));
            int punt1 = (imprimirResultado(tablero)).charAt(30) - '0';
            int punt2 = (imprimirResultado(tablero)).charAt(53) - '0';
            guardarResultados(punt1, punt2, tablero);
            guardarMatriz(jugador, filas, columnas, tablero);
            jugarOtraVez(in);
        }


    }

    public static boolean volverMenu(Scanner in) {
        boolean volver = false;
        boolean continuar = true;
        while (!volver) {
            System.out.println();
            System.out.println("Inserte 1 para volver, 0 para terminar");
            String respuesta = in.next();
            if (respuesta.charAt(0) - '0' == 1) {
                System.out.println("Volviendo al menu...");
                volver = true;
            } else if (respuesta.charAt(0) - '0' == 0) {
                volver = true;
                continuar = false;
            } else {
                System.out.println("Entrada no válida");

            }
        }
        return continuar;
    }

    public static void jugarOtraVez(Scanner in) {
        boolean volver = false;
        while (!volver) {
            System.out.println("¿Quieres jugar otra partida? (1 para si, 0 para no)");
            String respuesta = in.next();
            if (respuesta.length() == 1) {

                if (respuesta.charAt(0) - '0' == 1) {
                    volver = true;
                    nuevaPartida(in);
                } else if (respuesta.charAt(0) - '0' == 0) {
                    volver = true;
                    System.out.println("Volviendo al menu...");

                }else{
                    System.out.println("Entrada no válida");
                }

            } else {
                System.out.println("Entrada no válida");
            }
        }

    }

    public static void guardarMatriz(int jugador, int filas, int columnas, String[][] tablero) {
        PrintWriter matriz = null;
        try {
            matriz = new PrintWriter(new FileWriter("matriz.txt"));
            matriz.println(jugador);
            matriz.println(filas);
            matriz.println(columnas);
            for (int i = 0; i < tablero.length; i++) {
                for (int j = 0; j < tablero[0].length; j++) {
                    matriz.println(tablero[i][j]);
                }
            }
            matriz.close();
        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    public static void guardarResultados(int puntu1, int puntu2, String[][] tablero)       {
        PrintWriter fichero = null;
        try {
            fichero = new PrintWriter(new FileWriter("resultados.txt", true));
            fichero.println("[" + new Date() + "] Tam: " + tablero.length / 2 + "x" + tablero[0].length / 2
                    + "     Jugador 1: " + puntu1 + " vs.  " + "Jugador 2: " + puntu2);
            fichero.close();
        } catch (IOException e) {
            System.out.println("Error");
        }

    }

    public static String imprimirResultado(String[][] tablero) {
        String x = "";
        int contjug1 = 0;
        int contjug2 = 0;
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j].equals("# ")) {
                    contjug1++;
                } else if (tablero[i][j].equals("* ")) {
                    contjug2++;
                }
            }
        }
        x = "Juego Terminado !!\nJugador 1: " + contjug1 + " cuadrados\nJugador 2: " + contjug2 + " cuadrados";
        return x;
    }
    
    public static boolean comprobarInput(char caracter, String[][] tablero) {
        boolean esta = false;
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (i % 2 == 0 && j % 2 != 0) {
                    if (tablero[i][j].charAt(1) == caracter) {
                        esta = true;
                    }
                } else if (i % 2 != 0 && j % 2 == 0) {
                    if (tablero[i][j].charAt(0) == caracter) {
                        esta = true;
                    }
                }
            }
        }
        return esta;
    }

    public static boolean verificarCuadrado(String tablero[][], int jugador) {
        boolean hacerCuadrado = false;
        for (int i = 1; i < tablero.length - 1; i += 2) {
            for (int j = 1; j < tablero[0].length - 1; j += 2) {
                if (tablero[i - 1][j].charAt(1) == '-' &&
                        tablero[i + 1][j].charAt(1) == '-' &&
                        tablero[i][j - 1].charAt(0) == '|' &&
                        tablero[i][j + 1].charAt(0) == '|') {
                    if (tablero[i][j].charAt(0) == ' ') {
                        if (jugador == 1) {
                            tablero[i][j] = "# ";
                        } else if (jugador == 2) {
                            tablero[i][j] = "* ";
                        }
                        hacerCuadrado = true;
                    }
                }
            }
        }
        if (hacerCuadrado) {
            System.out.println();
            System.out.println("[Jugador " + jugador + "] ha completado el cuadrado");
            imprimirMatriz(tablero);
        }
        return hacerCuadrado;
    }

    public static int selecionarJugador() {
        int jugador = 0;
        int turno = (int) (Math.random() * 2 + 1);
        if (turno == 1) {
            jugador = 1;
        } else {
            jugador = 2;
        }
        return jugador;
    }

    public static void imprimirMatriz(String matriz[][]) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static char obtenerLetra(char letra) {
        if (letra == 'Z') {
            letra = 'a'; // Pasar de Z a a
        } else if (letra == 'z') {
            letra = '0'; // Pasar de z a 0
        } else if (letra == '9') {
            letra = ' '; // Pasar de 9 a espacio
        } else {
            letra = (char) (letra + 1); // Incrementar el carácter
        }
        return letra;
    }

}
