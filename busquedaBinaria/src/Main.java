import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);
        File fichero = new File("C:\\Users\\DAVID\\Documents\\FERNANDA MAYERLY ARIZA VARGAS");
        String[] ficheros = fichero.list();

        if (ficheros == null) {
            System.out.println("Carpeta vacia");
            return;
        }
        Arrays.sort(ficheros);
        System.out.println("La carpeta tiene " + ficheros.length + " archivos/carpetas");
        System.out.println("Ingrese la posicion de la carperta que quiere consuntar ( 0 a " +(ficheros.length-1) +" ): ");
        int posicion = sc.nextInt();

        if(posicion>=0 && posicion<ficheros.length){
            String carperta = ficheros[posicion];
            File archivo =  new File(fichero,carperta);

            System.out.println("\n Acceso directo a la pocion " + posicion + " : ");
            System.out.println("Nombre del archivo/carperta: \n " + archivo);

            if(archivo.isDirectory()){
                System.out.println("Tipo : Carperta");
            }else {
                System.out.println("Tipo : Archivo");
                System.out.println("Tamaño: " + archivo.length() + "bytes");
            }
        }else {
            System.out.println("No existe posicion");
            sc.close();
        }
    }
}

