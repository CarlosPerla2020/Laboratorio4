package com.ufg.laboratorio4;

import java.util.Comparator;

// Aqui estan los criterios para ordenar (carnet, apellido y promedio)
// Autor: Carlos Perla
public final class ComparadoresAlumno {

    private ComparadoresAlumno() {
    }

    // carnet de menor a mayor
    public static final Comparator<Alumno> POR_CARNET = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a1, Alumno a2) {
            return a1.getCarnet().compareTo(a2.getCarnet());
        }
    };

    // apellido de la A a la Z, si se repite el apellido se compara el nombre
    public static final Comparator<Alumno> POR_APELLIDO = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a1, Alumno a2) {
            int resultado = a1.getApellido().compareToIgnoreCase(a2.getApellido());
            if (resultado == 0) {
                resultado = a1.getNombre().compareToIgnoreCase(a2.getNombre());
            }
            return resultado;
        }
    };

    // promedio de mayor a menor (por eso va a2 primero)
    public static final Comparator<Alumno> POR_PROMEDIO_DESC = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a1, Alumno a2) {
            return Double.compare(a2.getPromedio(), a1.getPromedio());
        }
    };
}
