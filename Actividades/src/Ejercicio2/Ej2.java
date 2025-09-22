package Ficheros.Actividad.Ejercicio2;

import java.io.*;
import java.util.Scanner;

// Crea un programa que pida al usuario el nombre de un fichero de texto y muestre todo su contenido en pantalla.
// Tras cada 24 líneas, deberá hacer una pausa hasta que el usuario pulse Intro.

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fichero;
        String linea;
        int contador = 0;

        System.out.println("Escribe el nombre de un fichero de texto: ");
        fichero = sc.nextLine();

        try (BufferedReader f = new BufferedReader(new FileReader("src/Ejercicio2a/" + fichero))) {

            while ((linea = f.readLine()) != null) {
                System.out.println(linea);
                contador++;

                if (contador % 24 == 0) {
                    System.out.println(" ");
                    System.out.print("Pulsa intro");
                    sc.nextLine();
                }
            }

            if (contador == 0) {
                System.out.println("El fichero está vacío.");
            } else {
                System.out.println("Fin del archivo");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: el fichero '" + fichero + "' no existe.");
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
}
