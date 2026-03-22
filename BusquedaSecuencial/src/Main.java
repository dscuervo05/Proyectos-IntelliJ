import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int fs = sc.nextInt();
        int n = sc.nextInt();
        int arreglo[] = new int[n];


        for (int i = 0; i < n; i++) {
            arreglo[i] = sc.nextInt();
        }

        int index = busqueda(arreglo, fs, n);
        if (index == -1) {
            System.out.println("No existe el arreglo");
        } else {
            System.out.println("El arreglo es: " + index);
        }

    }
    static int busqueda(int arreglo[], int m, int n) {
        int index = -1;
        for (int i = 0; i < m; i++) {
            if (arreglo[i] == m ) {
                index = i;
                break;
            } else {
                index = -1;
            }
        }
        return index;
    }

}