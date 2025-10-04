/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mis_notas.txt;

/**
 *
 * @author Marco Jacho
 */
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Mis_NotasTxt {

    public static void main(String[] args) {
        // Escritura en el archivo
        try {
            // PrintWriter nos permite escribir líneas de texto fácilmente
            try ( // FileWriter se encarga de escribir en el archivo
                    FileWriter archivo = new FileWriter("mis_notas.txt"); // PrintWriter nos permite escribir líneas de texto fácilmente
                    PrintWriter escritor = new PrintWriter(archivo)) {
                
                // Escribimos tres notas personales
                escritor.println("Esta semana aprendí a usar archivos en Java.");
                escritor.println("Sería interesante automatizar tareas.");
                escritor.println("Podría escribir un diario digital usando archivos.");
              }
            
            System.out.println("Archivo escrito correctamente.\n");

        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo: " + e.getMessage());
        }

        // Lectura del archivo
        try {
            // BufferedReader permite leer el archivo línea por línea
            try ( // FileReader abre el archivo para lectura
                    FileReader archivoLectura = new FileReader("mis_notas.txt"); // BufferedReader permite leer el archivo línea por línea
                    BufferedReader lector = new BufferedReader(archivoLectura)) {
                
                String linea;
                
                // Leemos cada línea hasta que no haya más
                while ((linea = lector.readLine()) != null) {
                    System.out.println("Nota: " + linea);
                }
                
            }

        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
        }
    }
}
    

