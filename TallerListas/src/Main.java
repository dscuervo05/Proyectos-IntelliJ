import java.util.*;

public class Main {

   /* public void Dados() {
        Scanner sc = new Scanner(System.in);
        int min = 1;
        int max = 6;

        System.out.println("Cuantas veces quiere lanazar el dado? ");
        int num = sc.nextInt();

        for(int i=1;i<=num;i++){
            int numrambo = (int)(Math.random()*(max-min+1)+min);
            System.out.println("Lanzamineto : " + i + " salio el numero " + numrambo);
        }
        sc.close();
    }*/

    public void residencia (){

        Scanner sc = new Scanner(System.in);
        int pisos;

        do {
            System.out.println("ingrese de cuantos pisos tiene la dificacion residencial : ");
            pisos = sc.nextInt();
            if (pisos == 1) {
                System.out.println("De un solo piso no se requiere alevador");
            } else if (pisos >=2 && pisos <= 5) {
                System.out.println("Se requiere 1 elevador ");
            } else if (pisos>=6 && pisos <=10) {
                System.out.println("Se requiere 2 elevadores ");
            } else if (pisos >= 11 && pisos <= 15) {
                System.out.println("Se requiere 3 elevadores ");
            }else {
                System.out.println("pisos no valido");
            }

        }
        while (sc.nextInt()==1);
            sc.nextInt();
    }


    public static void main(String[] args) {


    }
}