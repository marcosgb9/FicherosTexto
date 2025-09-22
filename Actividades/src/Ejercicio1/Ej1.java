package Ficheros.Actividad.Ejercicio1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//  Crea un programa que pida frases al usuario y las guarde en un fichero de texto, cada frase en una línea.
public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Introduce una frase:");
        String f1 = sc.nextLine();

        System.out.println("Introduce otra frase:");
        String f2 = sc.nextLine();

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("src/Ejercicio1/actividad1.txt"))) {

            escritor.write(f1);
            escritor.newLine();
            escritor.write(f2);

            System.out.println("El archivo se ha escrito correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}