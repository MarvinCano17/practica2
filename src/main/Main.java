package main;

import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);
    //verificaciones globales
    static int veri1 = 0;
    static int veri2 = 0;

    public static void main(String[] args) {
        String[] jugadores = new String[2];
        String[][] tabla = new String[3][3];
        menu(jugadores, tabla);
    }

    public static void menu(String jugadores[], String tabla[][]) {
        int op;
        do {
            System.out.println("/// BIENVENIDO AL TOTITO///");
            System.out.println("1. Añadir jugadores: ");
            System.out.println("2. Juega jugador 1: ");
            System.out.println("3. Juega jugador 2: ");
            System.out.println("4. Validar ganador: ");
            System.out.println("5. SALIR");
            System.out.print("Por favor seleccione una opcion: ");
            op = teclado.nextInt();
            Mostrartabla(tabla);
            switch (op) {
                case 1:
                    Js(jugadores);
                    break;
                case 2:
                    if (veri1 == 0) {
                        j1(tabla, jugadores);
                    Mostrartabla(tabla);
                    veri1++;
                    }else{
                        System.out.println("Es turno del jugador 2");
                    }
                    break;
                case 3:
                    j2(tabla, jugadores);
                    Mostrartabla(tabla);
                    if (veri2 == 0) {
                        j2(tabla, jugadores);
                    Mostrartabla(tabla);
                    veri2++;
                    }else{
                        System.out.println("Es turno del jugador 1");
                    }
                    break;
                case 4:
                    VG(tabla, jugadores);
                    Mostrartabla(tabla);
                    break;
            }
        } while (op != 5);
    }

    public static void Mostrartabla(String[][] tabla) {
        System.out.println("//// MOSTRANDO TABLA ///");
        for (int i = 0; i < tabla.length; i++) {
            for (int j = 0; j < tabla[0].length; j++) {
                System.out.print(tabla[i][j] + "  ");
            }
            System.out.println(" ");
        }
    }

    public static void Js(String jugadores[]) {
        System.out.println("/// LLENANDO NOMBRE ////");
        for (int i = 0; i < jugadores.length; i++) {
            System.out.print("Ingrese el nombre del jugador: [" + i + "] = ");
            String nombre = teclado.next();
            jugadores[i] = nombre;
        }
    }

    public static void j1(String tabla[][], String jugadores[]) {
        System.out.println("J1 " + jugadores[0]);
        System.out.println("Jugador " + jugadores[0] + " te toco la letra X");
        Mostrartabla(tabla);
        System.out.println("Ingresa el numero de fila :");
        int fila1 = teclado.nextInt();
        System.out.println("Ingresa el numero de columna : ");
        int fila2 = teclado.nextInt();
        for (int i = 0; i < tabla.length; i++) {
            for (int j = 0; j < tabla[0].length; j++) {
                if (fila1 == i && fila2 == j && tabla[i][j] == null) {
                    tabla[i][j] = "X";
                    Mostrartabla(tabla);
                } else if (tabla[i][j] != null) {
                    Mostrartabla(tabla);
                    System.out.println("ERROR: espacio en uso por: ");
                }

            }
        }
        veri2 = 0;
    }
    
    public static void j2(String tabla[][], String jugadores[]) {
        System.out.println("J2 " + jugadores[1]);
        System.out.println("Jugador " + jugadores[1] + " te toco la letra O");
        Mostrartabla(tabla);
        System.out.println("Ingresa el numero de fila :");
        int fila1 = teclado.nextInt();
        System.out.println("Ingresa el numero de columna : ");
        int fila2 = teclado.nextInt();
        for (int i = 0; i < tabla.length; i++) {
            for (int j = 0; j < tabla[0].length; j++) {
                if (fila1 == i && fila2 == j && tabla[i][j] == null) {
                    tabla[i][j] = "O";
                    Mostrartabla(tabla);
                } else if (tabla[i][j] != null) {
                    Mostrartabla(tabla);
                    System.out.println("ERROR: espacio en uso");
                }

            }
        }
    }
    
    public static void VG(String tabla[][], String jugadores []) {
        //VALIDACION DE JUGADOR 1
        
        if (tabla[0][0] == "X" && tabla[0][1] == "X" && tabla[0][2] == "X") {
            System.out.println("Jugador 1" + jugadores[0]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[1][0] == "X" && tabla[1][1] == "X" && tabla[1][2] == "X") {
            System.out.println("Jugador 1" + jugadores[0]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[2][0] == "X" && tabla[2][1] == "X" && tabla[2][2] == "X") {
            System.out.println("Jugador 1" + jugadores[0]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!!");
        } else if (tabla[0][0] == "X" && tabla[1][0] == "X" && tabla[2][0] == "X") {
            System.out.println("Jugador 1" + jugadores[0]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[0][1] == "X" && tabla[1][1] == "X" && tabla[2][1] == "X") {
            System.out.println("Jugador 1" + jugadores[0]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[0][2] == "X" && tabla[1][2] == "X" && tabla[2][2] == "X") {
            System.out.println("Jugador 1" + jugadores[0]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        }
        
        //VALIDACION DE JUGADOR 2

        if (tabla[0][0] == "O" && tabla[0][1] == "O" && tabla[0][2] == "O") {
            System.out.println("Jugador 2" + jugadores[1]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[1][0] == "O" && tabla[1][1] == "O" && tabla[1][2] == "O") {
            System.out.println("Jugador 2" + jugadores[1]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[2][0] == "O" && tabla[2][1] == "O" && tabla[2][2] == "O") {
            System.out.println("Jugador 2" + jugadores[1]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[0][0] == "O" && tabla[1][0] == "O" && tabla[2][0] == "O") {
            System.out.println("Jugador 2" + jugadores[1]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[0][1] == "O" && tabla[1][1] == "O" && tabla[2][1] == "O") {
            System.out.println("Jugador " + jugadores[1]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        } else if (tabla[0][2] == "O" && tabla[1][2] == "O" && tabla[2][2] == "O") {
            System.out.println("Jugador 2" + jugadores[1]);
            System.out.println("TU ERES EL GANADOOOR!!!!!!");
        }
    }
}
