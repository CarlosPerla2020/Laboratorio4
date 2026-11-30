package com.ufg.laboratorio4;

import java.io.IOException;
import java.util.Scanner;

// Clase principal con el menu
// Si no se manda otra ruta, lee el Excel que esta en data/Alumnos.xlsx
// Autor: Carlos Perla
public class Main {

    private static final String RUTA_POR_DEFECTO = "data/Alumnos.xlsx";

    public static void main(String[] args) {
        String ruta = args.length > 0 ? args[0] : RUTA_POR_DEFECTO;
        GestionAlumnos gestion = new GestionAlumnos();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1 -> importar(gestion, ruta);
                case 2 -> {
                    if (verificarDatos(gestion)) {
                        gestion.mostrar("ESTUDIANTES IMPORTADOS");
                    }
                }
                case 3 -> {
                    if (verificarDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_CARNET);
                        gestion.mostrar("ORDENADOS POR CARNET (ASCENDENTE) - Selection Sort");
                    }
                }
                case 4 -> {
                    if (verificarDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_APELLIDO);
                        gestion.mostrar("ORDENADOS POR APELLIDO (ASCENDENTE) - Selection Sort");
                    }
                }
                case 5 -> {
                    if (verificarDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_PROMEDIO_DESC);
                        gestion.mostrar("ORDENADOS POR PROMEDIO (DESCENDENTE) - Selection Sort");
                    }
                }
                case 6 -> System.out.println("\nSaliendo del programa. ¡Hasta pronto!");
                default -> System.out.println("\nOpción no válida. Ingrese un número del 1 al 6.");
            }
        } while (opcion != 6);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("   LABORATORIO 4 - GESTIÓN DE ALUMNOS (POI)   ");
        System.out.println("==============================================");
        System.out.println(" 1. Importar estudiantes desde Excel");
        System.out.println(" 2. Mostrar estudiantes importados");
        System.out.println(" 3. Ordenar por carnet (ascendente)");
        System.out.println(" 4. Ordenar por apellido (ascendente)");
        System.out.println(" 5. Ordenar por promedio (descendente)");
        System.out.println(" 6. Salir");
        System.out.println("==============================================");
        System.out.print("Seleccione una opción: ");
    }

    // si escriben letras en vez de numero devuelve -1 y sale "opcion no valida"
    private static int leerOpcion(Scanner sc) {
        if (!sc.hasNextLine()) {
            return 6;
        }
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void importar(GestionAlumnos gestion, String ruta) {
        try {
            System.out.println("\nLeyendo archivo: " + ruta);
            int total = gestion.importar(ruta);
            System.out.println("Se crearon " + total + " objetos Alumno y se almacenaron en el ArrayList.");
            if (gestion.getFilasInvalidas() > 0) {
                System.out.println("Filas omitidas por datos inválidos: " + gestion.getFilasInvalidas());
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo Excel: " + e.getMessage());
        }
    }

    // para que no deje ordenar si todavia no se ha importado nada
    private static boolean verificarDatos(GestionAlumnos gestion) {
        if (gestion.estaVacia()) {
            System.out.println("\nNo hay estudiantes cargados. Primero use la opción 1.");
            return false;
        }
        return true;
    }
}
