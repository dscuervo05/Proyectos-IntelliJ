import java.util.*;

public class Main {

    private int [] [] matriz = {{6,32,3,34,35,1},{7,11,27,28,8,30},{19,14,16,15,23,24},
            {18,20,22,21,17,13},{25,29,10,9,26,12},{36,5,33,4,2,31}};

    public void MostrarMatriz(){

        System.out.println("Matriz");
        for(int i=0;i< matriz.length;i++){
            for(int j=0;j<matriz[i].length;j++){
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public void DiagonalSuma(){
        List <Integer> diagonal = new ArrayList<>();
        int suma = 0;
        for(int i=0;i<matriz.length;i++){
            diagonal.add(matriz[i][i]);
            suma+=matriz[i][i];
        }
        System.out.println("La diaginal de la matriz es : " + diagonal);
        System.out.println("La Suma de la matriz es : " + suma);
    }

    public void ColumnaSuma(){
        List <Integer> columna = new ArrayList<>();
        int suma = 0;
        for(int i=0;i<matriz.length;i++){
            columna.add(matriz[i][4]);
            suma+=matriz[i][4];
        }
        System.out.println("La quinta columana es : " + columna);
        System.out.println("La suma es : " + suma);
    }

    public void DiagonalInversaSuma(){
        List <Integer> diagonal = new ArrayList<>();
        int suma = 0;
        for(int i=0;i<matriz.length;i++){
            diagonal.add(matriz[i][matriz.length-1-i]);
            suma+=matriz[i][matriz.length-1-i];
        }
        System.out.println("Diagonal inversa de la matriz es : " + diagonal);
        System.out.println("La suma de inversa es : " + suma);
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.MostrarMatriz();
        m.DiagonalSuma();
        m.ColumnaSuma();
        m.DiagonalInversaSuma();
    }
}