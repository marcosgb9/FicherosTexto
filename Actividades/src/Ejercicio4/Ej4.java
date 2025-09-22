package Ficheros.Actividad.Ejercicio4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Crea un programa que pida al usuario el nombre de un fichero de texto, cuente cuántas líneas contiene,
// cree un array y guarde todas ellas, para luego mostrarlas en pantalla en orden contrario (de la última a la primera).
public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre del fichero: ");
        String fichero = sc.nextLine();

        List<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/Ejercicio4/" + fichero))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }

            System.out.println("Contenido en orden inverso: ");
            for (int i = lineas.size() - 1; i >= 0; i--) {
                System.out.println(lineas.get(i));
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
}
