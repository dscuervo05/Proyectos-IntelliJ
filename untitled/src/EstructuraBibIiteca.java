import java.util.ArrayList;
import java.util.List;

class Biblioteca{
    String titulo;
    List<Biblioteca> subbibliotecas;
    public Biblioteca(String titulo){
        this.titulo = titulo;
        this.subbibliotecas = new ArrayList<>();
    }
    public void agregarsubbiblioteca(Biblioteca biblioteca){
        this.subbibliotecas.add(biblioteca);
    }
    public void mostrar(String Prefijo){
        System.out.println(Prefijo + "- " + titulo);
        for (Biblioteca sub:subbibliotecas){
            sub.mostrar(Prefijo + "  ");
        }
    }
}

public class EstructuraBibIiteca {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca("Biblioteca Luis Angel Arango");
        //
        Biblioteca Accion = new Biblioteca("Accion");
        Biblioteca Ficcion = new Biblioteca("Ficcion");
        Biblioteca Ciencia = new Biblioteca("Ciencia");
        Biblioteca Historia = new Biblioteca("Historia");
        //
        biblioteca.agregarsubbiblioteca(Accion);
        biblioteca.agregarsubbiblioteca(Ficcion);
        biblioteca.agregarsubbiblioteca(Ciencia);
        biblioteca.agregarsubbiblioteca(Historia);
        //
        Biblioteca Estante1 = new Biblioteca("Estante 1");
        Biblioteca Estante2 = new Biblioteca("Estante 2");
        Biblioteca Estante3 = new Biblioteca("Estante 3");

        Accion.agregarsubbiblioteca(Estante1);
        Accion.agregarsubbiblioteca(Estante2);
        Accion.agregarsubbiblioteca(Estante3);

        Estante1.agregarsubbiblioteca(new Biblioteca("DC"));
        Estante1.agregarsubbiblioteca(new Biblioteca("Marvel"));
        Estante2.agregarsubbiblioteca(new Biblioteca("Matarife"));
        Estante3.agregarsubbiblioteca(new Biblioteca("Duro de matar"));
        //
        Biblioteca Estante4 = new Biblioteca("Estante 4");
        Biblioteca Estante5 = new Biblioteca("Estante 5");
        Biblioteca Estante6 = new Biblioteca("Estante 6");

        Ficcion.agregarsubbiblioteca(Estante4);
        Ficcion.agregarsubbiblioteca(Estante5);
        Ficcion.agregarsubbiblioteca(Estante6);

        Estante4.agregarsubbiblioteca(new Biblioteca("La ficcion supera la realidad"));
        Estante5.agregarsubbiblioteca(new Biblioteca("La derecha es buen"));
        Estante6.agregarsubbiblioteca(new Biblioteca("Super O"));

        //
        Biblioteca Estante7 = new Biblioteca("Estante 7");
        Biblioteca Estante8 = new Biblioteca("Estante 8");
        Biblioteca Estante9 = new Biblioteca("Estante 9");

        Ciencia.agregarsubbiblioteca(Estante7);
        Ciencia.agregarsubbiblioteca(Estante8);
        Ciencia.agregarsubbiblioteca(Estante9);

        Estante7.agregarsubbiblioteca(new Biblioteca("Fisica 1"));
        Estante7.agregarsubbiblioteca(new Biblioteca("Programacion 2"));
        Estante8.agregarsubbiblioteca(new Biblioteca("La ciencia de la cosas"));
        Estante9.agregarsubbiblioteca(new Biblioteca("Ciencia 2"));

        //
        Biblioteca Estante10 = new Biblioteca("Estante 10");
        Biblioteca Estante11 = new Biblioteca("Estante 11");

        Historia.agregarsubbiblioteca(Estante10);
        Historia.agregarsubbiblioteca(Estante11);

        Estante10.agregarsubbiblioteca(new Biblioteca("Primera Guerra mundial"));
        Estante10.agregarsubbiblioteca(new Biblioteca("Segunda Guerra mundial"));
        Estante11.agregarsubbiblioteca(new Biblioteca("Guerra de Korea"));
        Estante11.agregarsubbiblioteca(new Biblioteca("Grito de la independecia"));

        //
        System.out.println("Biblioteca : ");
        biblioteca.mostrar(" ");
    }
}
