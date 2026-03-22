import java.util.ArrayList;
import java.util.List;
class Familiar {
    String nombre;
    List<Familiar> subfamilia;
    public Familiar(String nombre) {
        this.nombre = nombre;
        this.subfamilia = new ArrayList<>();
    }
    public void agregarSubfamilia(Familiar subfamilia) {
        this.subfamilia.add(subfamilia);
    }
    public void mostrar(String prefijo){
        System.out.println(prefijo + "- " +  nombre);
        for(Familiar sub : subfamilia){
            sub.mostrar(prefijo + "  ");
        }
    }
}
public class ArbolFamiliar {
    public static void main(String[] args) {
        //raiz
        Familiar Bisabuela = new Familiar("Benigno Cardenas");

        //Hijos de bisabueas
        Familiar Abuelo = new Familiar("Ines Cardenas");
        Familiar TiaAbuela = new Familiar("Julia Cardenas");
        Familiar TioAbuelo = new Familiar("Fidel Cardenas");
        Familiar TioAbuelo2 = new Familiar("Hector Cardenas");
        Familiar TiaAbuela2 = new Familiar("Elvira Cardenas");
        Familiar TioAbuelo3 = new Familiar("Misael Cardenas");
        Familiar TioAbuelo4 = new Familiar("Rafael Cardenas ");

        Bisabuela.agregarSubfamilia(Abuelo);
        Bisabuela.agregarSubfamilia(TiaAbuela);
        Bisabuela.agregarSubfamilia(TioAbuelo);
        Bisabuela.agregarSubfamilia(TioAbuelo2);
        Bisabuela.agregarSubfamilia(TiaAbuela2);
        Bisabuela.agregarSubfamilia(TioAbuelo3);
        Bisabuela.agregarSubfamilia(TioAbuelo4);

        //Familia abuela Ines hijos de ella (Madre y Tios)
        Familiar Madre = new Familiar("Bibiana Caviedes");
        Familiar Tia = new Familiar("Cristina Caviedes");
        Familiar Tio = new Familiar("Pedro Caviedes");
        Familiar Tio1 = new Familiar("Eduardo Caviedes");

        Abuelo.agregarSubfamilia(Madre);
        Abuelo.agregarSubfamilia(Tia);
        Abuelo.agregarSubfamilia(Tio);
        Abuelo.agregarSubfamilia(Tio1);

        //Familia Madre Bibiana hijos (Hermanos)
        Madre.agregarSubfamilia(new  Familiar("Nelson Cuervo"));
        Madre.agregarSubfamilia(new  Familiar("David Cuervo"));

        Familiar Hermano = new Familiar("Nicolas Cuervo");
        Madre.agregarSubfamilia(Hermano);

        Hermano.agregarSubfamilia(new  Familiar("Nabi Cuervo"));
        Madre.agregarSubfamilia(new  Familiar("Samuel Cuervo"));

        //Familia Tio Pedro hijos(Primos)

        Familiar Primo = new Familiar("Jonathan Caviedes");
        Familiar Prima = new Familiar("Marcela Caviedes");
        Tio.agregarSubfamilia(Primo);
        Tio.agregarSubfamilia(Prima);

        Primo.agregarSubfamilia(new Familiar("Andre Caviedes"));
        Primo.agregarSubfamilia(new Familiar("Juana Caviedes"));
        Prima.agregarSubfamilia(new  Familiar("Martina Mendez"));
        
        Tio.agregarSubfamilia(new  Familiar("Alisson Caviedes"));

        //Familia Tia Cristina hijos(Primos)
        Tia.agregarSubfamilia(new  Familiar("Duvan Garzon"));
        Tia.agregarSubfamilia(new  Familiar("Angie Alvarez"));
        Tia.agregarSubfamilia(new  Familiar("Laura Alvarez"));

        //Familia Fidel
        TioAbuelo.agregarSubfamilia(new Familiar("Nancy Cardenas Caviedes"));
        TioAbuelo.agregarSubfamilia(new Familiar("Orlando Cardenas Caviedes "));
        TioAbuelo.agregarSubfamilia(new  Familiar("Dora Cardenas Caviedes"));
        TioAbuelo.agregarSubfamilia(new  Familiar("Jorge Cardenas Caviedes"));
        TioAbuelo.agregarSubfamilia(new  Familiar("Carolina Cardenas Caviedes"));

        // Familia Héctor Cardenas TioAbuelo2
        TioAbuelo2.agregarSubfamilia(new Familiar("Martha Cardenas Delgado "));
        TioAbuelo2.agregarSubfamilia(new  Familiar("Héctor Cardenas Delgado"));
        TioAbuelo2.agregarSubfamilia(new  Familiar("Patricia Cardenas Delgado"));
        TioAbuelo2.agregarSubfamilia(new  Familiar("Nubia Cardenas Delgado"));
        TioAbuelo2.agregarSubfamilia(new  Familiar("Sandra Cardenas Delgado"));

        //Familia Julia Cardenas TiaAbuela
        TiaAbuela.agregarSubfamilia(new  Familiar("Nidia Lugo Cardenas"));
        TiaAbuela.agregarSubfamilia(new  Familiar("Gabriel Lugo Cardenas"));
        TiaAbuela.agregarSubfamilia(new  Familiar("Héctor Lugo Cardenas"));
        TiaAbuela.agregarSubfamilia(new  Familiar("Rodrigo Lugo Cardenas"));

        // Familia Elvira Cardenas TiaAbuela2
        TiaAbuela2.agregarSubfamilia(new  Familiar("Óscar Cardenas Cruz"));

        //Familia Misael Cardenas TioAbuelo3
        TioAbuelo3.agregarSubfamilia(new  Familiar("Diana Cardenas Caviedes"));
        TioAbuelo3.agregarSubfamilia(new  Familiar("Michell Cardenas Caviedes"));

        //Familia Rafael Cardenas TioAbuelo4
        TioAbuelo4.agregarSubfamilia(new  Familiar("Marcos Cardenas Caviedes"));
        TioAbuelo4.agregarSubfamilia(new  Familiar("Omar Cardenas Caviedes"));

        System.out.println("Estructura Familiar");
        Bisabuela.mostrar("  ");
    }
}