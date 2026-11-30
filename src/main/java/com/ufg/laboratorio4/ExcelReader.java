package com.ufg.laboratorio4;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

// Lee el archivo de Excel con Apache POI y devuelve la lista de alumnos
// Orden de columnas: Carnet, Nombre, Apellido, Edad, Carrera, Promedio, AnioIngreso
// Autor: Carlos Perla
public class ExcelReader {

    private static final int COLUMNAS = 7;
    private final DataFormatter formatter = new DataFormatter();
    private int filasInvalidas;

    public ArrayList<Alumno> leerAlumnos(String rutaArchivo) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        filasInvalidas = 0;

        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            throw new IOException("No se encontró el archivo: " + archivo.getAbsolutePath());
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet hoja = workbook.getSheetAt(0);

            // empiezo en 1 porque la fila 0 son los encabezados
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null || filaVacia(fila)) {
                    continue;
                }
                try {
                    alumnos.add(convertirFila(fila));
                } catch (IllegalArgumentException e) {
                    // si una fila viene mal no se cae el programa, solo se salta
                    filasInvalidas++;
                    System.out.println("  [Aviso] Fila " + (i + 1) + " omitida: " + e.getMessage());
                }
            }
        }
        return alumnos;
    }

    public int getFilasInvalidas() {
        return filasInvalidas;
    }

    // toma cada celda de la fila y arma el objeto Alumno
    private Alumno convertirFila(Row fila) {
        String carnet = leerTexto(fila.getCell(0));
        String nombre = leerTexto(fila.getCell(1));
        String apellido = leerTexto(fila.getCell(2));
        int edad = (int) leerNumero(fila.getCell(3), "Edad");
        String carrera = leerTexto(fila.getCell(4));
        double promedio = leerNumero(fila.getCell(5), "Promedio");
        int anioIngreso = (int) leerNumero(fila.getCell(6), "AnioIngreso");

        if (carnet.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
            throw new IllegalArgumentException("carnet, nombre o apellido vacío");
        }
        return new Alumno(carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }

    // en el Excel el carnet esta como numero, con DataFormatter sale "2023001" y no "2023001.0"
    private String leerTexto(Cell celda) {
        if (celda == null) {
            return "";
        }
        return formatter.formatCellValue(celda).trim();
    }

    // lee edad, promedio y año. Si viene como texto tambien lo intenta convertir
    private double leerNumero(Cell celda, String columna) {
        if (celda == null) {
            throw new IllegalArgumentException(columna + " vacío");
        }
        if (celda.getCellType() == CellType.NUMERIC) {
            return celda.getNumericCellValue();
        }
        String texto = formatter.formatCellValue(celda).trim().replace(',', '.');
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(columna + " no numérico (\"" + texto + "\")");
        }
    }

    // revisa si la fila no tiene nada escrito
    private boolean filaVacia(Row fila) {
        for (int c = 0; c < COLUMNAS; c++) {
            if (!leerTexto(fila.getCell(c)).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
