import java.util.*;

public class Main {

    double [] notas = new double[5];

    public void IngresoDeNotas(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese las notas academicas \nIngrese la nota de 1 a 5");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota # " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
    }

    public double NotaMaxima(){
        double notaMaxima = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > notaMaxima){
                notaMaxima = notas[i];
            }
        }
        System.out.println("Nota Maxima: " + notaMaxima);;
        return notaMaxima;
    }

    public void Promedio(){
        double suma;
        double promedio;
        suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }
        promedio = suma / notas.length;
        System.out.println("El promedio de las notas son : " + promedio);
    }

    public void Aprobar(){
        double aprobar = 0;
        double reprobar = 0;
        for(double nota : notas){
            if(nota >= 3.0){
                aprobar++;
            }
            if (nota < 3){
                reprobar++;
            }
        }
        System.out.println("La cantidad de estudiantes aprobados es : "  + aprobar);
        System.out.println("la cantidad de estudiantes reprobados es : "  + reprobar);
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.IngresoDeNotas();
        obj.Promedio();<
        obj.NotaMaxima();
        obj.Aprobar();
    }
}