/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.archivosdetexto;

/**
 *
 * @author Mery Luje
 */import java.io.*; // Importamos las clases necesarias

public class ArchivosdeTexto {

    public static void main(String[] args) {
        // Llamamos a los métodos para escribir y luego leer el archivo
        escribirArchivo();
        leerArchivo();
    }

    // Escribir en el archivo mis_notas.txt
    public static void escribirArchivo() {
       
        try (FileWriter fw = new FileWriter("mis_notas.txt");
             PrintWriter pw = new PrintWriter(fw)) {

            // Notas personales
            pw.println("Hoy aprendí a manejar archivos en Java.");
            pw.println("Comprendí la diferencia entre FileWriter y PrintWriter.");
            pw.println("Practicar cada día me ayuda con la comprensión.");

            System.out.println("Archivo creado y notas escritas correctamente.");

        } catch (IOException e) {
            // Capturamos cualquier error de entrada/salida
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }

    // Lee el contenido del archivo línea por línea
    public static void leerArchivo() {
        
        try (BufferedReader br = new BufferedReader(new FileReader("mis_notas.txt"))) {

            String linea;
            
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

        } catch (FileNotFoundException e) {
            System.out.println("El archivo no fue encontrado.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}



