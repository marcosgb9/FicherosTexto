package Ficheros.Actividad.Ejercicio3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

// Crea un programa que pida al usuario el nombre de un fichero de texto y muestre en pantalla la cantidad de líneas de texto que contiene.
public class Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre del fichero: ");
        String fichero = sc.nextLine();

        int lineas = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("src/Ejercicio3/" + fichero))) {
            while (br.readLine() != null) {
                lineas++;
            }

            System.out.println("El fichero contiene " + lineas + " líneas.");
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
}
