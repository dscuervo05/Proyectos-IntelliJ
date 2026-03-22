import  java.io.*;

public class Main {
    public static void main(String[] args) {

        File fichero = new File("C:\\Users\\DAVID\\Documents\\FERNANDA MAYERLY ARIZA VARGAS");
        mostrarCarpeta(fichero);

    }
    public static void mostrarCarpeta(File fichero){

        if(fichero.exists()){
            File[] files = fichero.listFiles();
            for(int i=0; i<files.length; i++){
                System.out.println(files[i].getName());
                if(files[i].isDirectory()){
                    mostrarCarpeta(files[i]);
                }
            }
        }
    }

}