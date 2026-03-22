import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int Opcion;

        Personaje.PersonajeRoll.Guerrero g = new Personaje.PersonajeRoll.Guerrero();
        Personaje.PersonajeRoll.Mago m = new Personaje.PersonajeRoll.Mago();
        Personaje.PersonajeRoll.Elfo e = new Personaje.PersonajeRoll.Elfo();



            System.out.println("\n==== MENÚ DE PERSONAJES ====");
            System.out.println("1.Guerrero");
            System.out.println("2.Mago");
            System.out.println("3.Elfo");
            System.out.println("Salir");


            for (int i = 0; i < 3; i++) {
                System.out.print("Escoja la clase del personaje: ");
                Opcion = sc.nextInt();
                switch (Opcion) {
                    case 1 -> {
                        System.out.println("Guerrero");
                        Personaje.PersonajeRoll.Guerrero guerrero = new Personaje.PersonajeRoll.Guerrero();
                    }
                    case 2 -> {
                        System.out.println("Mago");
                        Personaje.PersonajeRoll.Mago mago = new Personaje.PersonajeRoll.Mago();
                    }
                    case 3 -> {
                        System.out.println("Elfo");
                        Personaje.PersonajeRoll.Elfo elfo = new Personaje.PersonajeRoll.Elfo();
                    }
                    case 0 -> {
                        System.out.println("Salir");
                    }
                }
                break;
            }
    }
}
