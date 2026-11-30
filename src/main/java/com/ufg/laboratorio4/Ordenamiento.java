package com.ufg.laboratorio4;

import java.util.ArrayList;
import java.util.Comparator;

// Ordenamiento por seleccion (Selection Sort)
// Recibe la lista y el comparator, asi sirve para cualquiera de los 3 criterios
// Autor: Carlos Perla
public final class Ordenamiento {

    private Ordenamiento() {
    }

    public static void selectionSort(ArrayList<Alumno> lista, Comparator<Alumno> comparador) {
        int n = lista.size();

        for (int i = 0; i < n - 1; i++) {
            // al inicio tomo como menor el de la posicion i
            int indiceMenor = i;

            // busco si hay uno menor en lo que falta de la lista
            for (int j = i + 1; j < n; j++) {
                if (comparador.compare(lista.get(j), lista.get(indiceMenor)) < 0) {
                    indiceMenor = j;
                }
            }

            // intercambio los dos alumnos
            if (indiceMenor != i) {
                Alumno temporal = lista.get(i);
                lista.set(i, lista.get(indiceMenor));
                lista.set(indiceMenor, temporal);
            }
        }
    }
}
