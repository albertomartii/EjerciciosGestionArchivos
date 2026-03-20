package GestionDelSistemaDeFicheros;

import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        /*
                    COLORES:
         */
        String RESET  = "\u001B[0m";  // Vuelve al color normal
        String ROJO   = "\u001B[31m";
        String VERDE  = "\u001B[32m";
        String AZUL   = "\u001B[34m";
        String AMARILLO = "\u001B[33m";
        String CYAN   = "\u001B[36m";


        File file = File.listRoots()[0];
        if (file.canRead()) {
            int cuenta = 1;

            System.out.println(CYAN + "########################################################################");
            System.out.println(CYAN + "# L I S T A  D E  A R C H I V O S  Y  D I R E C T O R I O S  D E : /   #");
            System.out.println(CYAN + "########################################################################");
            System.out.println();

            ArrayList<File> lista = new ArrayList();
            for (File f : file.listFiles()) {
                lista.add(f);
            }

            System.out.println(RESET + "0.- Directorio padre");
            for (File f : file.listFiles()) {

                if (f.isDirectory()) {
                    System.out.println(RESET + cuenta + ".- " + f.getName() + " <Directorio>");
                } else {
                    System.out.println(ROJO + cuenta + ".- " + f.getName() + " " + f.length() + " bytes");
                }
                cuenta++;
            }

            while (true) {
                System.out.println(CYAN + "########################################################################");
                System.out.println(CYAN + "# 0 - Directorio padre  |  -1 - Detener  |  >=1 - Mostrar contenido    #");
                System.out.println(CYAN + "########################################################################");
                Scanner teclado = new Scanner(System.in);
                int opcion =  teclado.nextInt();
                if (opcion == 0) {
                    System.out.println(file.getParent());
                }else if (opcion == -1) {
                    System.exit(0);
                }else{
                    File seleccionado = (File) lista.get(opcion - 1);

                    if (seleccionado.isDirectory()) {

                        // 3. Obtienes todos los archivos/carpetas que hay dentro
                        File[] contenido = seleccionado.listFiles();

                        // 4. Recorres y muestras cada uno
                        for (File f : contenido) {
                            if (f.isDirectory()) {
                                System.out.println(f.getName() + " <Directorio>");
                            } else {
                                System.out.println(f.getName() + " " + f.length() + " bytes");
                            }
                        }
                    }
                }
            }
        }
    }
}
