
import java.util.*;

public class Main {

    private Scanner sc =  new Scanner(System.in);
    private double [] numero;

    //solicito ingreso de numero, en lo cuales los datos quedan almacenadas en un array
    //se usa un for para para que sea repetivo el alcenamiento de datos

    public void IngresoDatos(){

        sc =  new Scanner(System.in);
        numero = new double[10];
        for(int i=0;i<10;i++){
            System.out.println("Ingrese el numero "+(i+1)+":");
            numero[i] = sc.nextDouble();
        }
    }

    public void Ordenar(){

        Arrays.sort(numero);//Este array hace el arreglo de los numero de menor a mayor
        System.out.println("Numeros ordenados" + Arrays.toString(numero)); //se imprime los numero ordenados

    }

    public double Mediana(){

        Arrays.sort(numero);
        int n= numero.length;
        if(n%2!=0){
            return numero [n/2];
        }
        else {
            int elemto1 = (n / 2)-1;
            int elemto2 = n / 2;
            return (numero [elemto1] + numero [elemto2]) / 2.0;
        }
    }

    public static void main(String[] args) {

        Main obj = new Main();
        obj.IngresoDatos();
        obj.Ordenar();
        obj.Mediana();
        System.out.println("La mediana es: " + obj.Mediana());

    }
}