package Ficheros.Actividad.Ejercicio5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//  Crea un programa que pida al usuario el nombre de un fichero de texto, guarde todas sus líneas en un array
//  y las vuelque a un nuevo fichero llamado "salida.txt", en orden contrario (de la última a la primera).

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre del fichero de entrada: ");
        String fichero = sc.nextLine();

        List<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/Ejercicio5/"+fichero))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }

            try (FileWriter fw = new FileWriter("src/Ejercicio5/salida.txt")) {
                for (int i = lineas.size() - 1; i >= 0; i--) {
                    fw.write(lineas.get(i) + "\n");
                }
            }

            System.out.println("El fichero salida.txt ha sido creado con el contenido invertido.");
        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
