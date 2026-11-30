package com.ufg.laboratorio4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

// Maneja el ArrayList de alumnos: importar, ordenar y mostrar
// Autor: Carlos Perla
public class GestionAlumnos {

    private static final String ENCABEZADO = String.format(
            "%-9s | %-10s | %-10s | %4s | %-28s | %8s | %4s",
            "Carnet", "Nombre", "Apellido", "Edad", "Carrera", "Promedio", "Año");
    private static final String SEPARADOR = "-".repeat(ENCABEZADO.length() + 5);

    private ArrayList<Alumno> alumnos = new ArrayList<>();
    private final ExcelReader lector = new ExcelReader();

    // carga los alumnos del Excel y devuelve cuantos se leyeron
    public int importar(String rutaArchivo) throws IOException {
        alumnos = lector.leerAlumnos(rutaArchivo);
        return alumnos.size();
    }

    public int getFilasInvalidas() {
        return lector.getFilasInvalidas();
    }

    public boolean estaVacia() {
        return alumnos.isEmpty();
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public void ordenar(Comparator<Alumno> criterio) {
        Ordenamiento.selectionSort(alumnos, criterio);
    }

    // imprime la tabla con todos los alumnos
    public void mostrar(String titulo) {
        System.out.println();
        System.out.println(titulo);
        System.out.println(SEPARADOR);
        System.out.println(String.format("%-3s  %s", "#", ENCABEZADO));
        System.out.println(SEPARADOR);
        for (int i = 0; i < alumnos.size(); i++) {
            System.out.println(String.format("%-3d  %s", i + 1, alumnos.get(i)));
        }
        System.out.println(SEPARADOR);
        System.out.println("Total de registros: " + alumnos.size());
    }
}
