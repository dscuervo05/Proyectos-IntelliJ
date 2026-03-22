import  java.util.ArrayList;
import  java.util.List;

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

        Familiar Bisabuelo = new Familiar("Leonardo Contreras");

        Familiar Abuela = new Familiar("Blanca Cecilia Contreras Ruiz");
        Familiar TioAbuelo1 = new Familiar("Mauro Efren Contreras");
        Familiar TiaAbuela1 = new Familiar("Maria Contreras");
        Familiar TiaAbuela2 = new Familiar("Emma Contreras");
        Familiar TioAbuelo2 = new Familiar("Manuel Contreras");
        Familiar TiaAbuela3 = new Familiar("Miriam Contreras");

        Bisabuelo.agregarSubfamilia(Abuela);
        Bisabuelo.agregarSubfamilia(TioAbuelo1);
        Bisabuelo.agregarSubfamilia(TiaAbuela1);
        Bisabuelo.agregarSubfamilia(TiaAbuela2);
        Bisabuelo.agregarSubfamilia(TioAbuelo2);
        Bisabuelo.agregarSubfamilia(TiaAbuela3);

        //
        Familiar Padre = new Familiar("José Nelson Cuervo Contreras");
        Familiar Tio = new Familiar("Sergio Alfonso Cuervo Contreras");
        Familiar Tia = new Familiar("Martha Cecilia Cuervo Contreras");

        Abuela.agregarSubfamilia(Padre);
        Abuela.agregarSubfamilia(Tio);
        Abuela.agregarSubfamilia(Tia);

        //Familia Padre
        Padre.agregarSubfamilia(new Familiar("Nelson Cuervo"));
        Padre.agregarSubfamilia(new Familiar("David Cuervo"));

        Familiar Hijo = new Familiar("Nicolas Cuervo");
        Padre.agregarSubfamilia(Hijo);

        Hijo.agregarSubfamilia(new Familiar("Nabi Cuervo"));

        Padre.agregarSubfamilia(new Familiar("Samuel Cuervo"));
        Padre.agregarSubfamilia(new Familiar("Sebastian Cuervo"));
        Padre.agregarSubfamilia(new Familiar("Gabriela Cuervo"));
        Padre.agregarSubfamilia(new Familiar("David Stiven Cuervo"));

        //Familia tio sergio
        Tio.agregarSubfamilia(new Familiar("Johana Cuervo Montilla"));
        Tio.agregarSubfamilia(new Familiar("Kevin Cuervo"));

        //Familia TioAbuelo1 Mauro Efren Contreras
        TioAbuelo1.agregarSubfamilia(new Familiar("Mauricio Conteras Medina"));
        TioAbuelo1.agregarSubfamilia(new Familiar("Martha Contreras Medina"));
        TioAbuelo1.agregarSubfamilia(new Familiar("Jenny Contreras Medina"));
        TioAbuelo1.agregarSubfamilia(new Familiar("Nestor Contreras Medina"));

        //Familia TiaAbuela1 Maria Contreras
        TiaAbuela1.agregarSubfamilia(new Familiar("Manuel Cordoba Contreras"));
        TiaAbuela1.agregarSubfamilia(new Familiar("Marisel Cordoba Contreras"));
        TiaAbuela1.agregarSubfamilia(new Familiar("Carlos Cordoba Contreras"));
        TiaAbuela1.agregarSubfamilia(new Familiar("Mery Cordoba Contreras"));

        //Familia TiaAbuela2 Emma Contreras
        TiaAbuela2.agregarSubfamilia(new Familiar("Juan de Dios Garzon Contreras"));
        TiaAbuela2.agregarSubfamilia(new Familiar("Jaime Garzon Contreras"));
        TiaAbuela2.agregarSubfamilia(new Familiar("Esther Garzon Contreras"));
        TiaAbuela2.agregarSubfamilia(new Familiar("Ana Garzon Contreras"));
        TiaAbuela2.agregarSubfamilia(new Familiar("Fray Garzon Contreras"));
        TiaAbuela2.agregarSubfamilia(new Familiar("Gloria Garzon Contreras"));

        //Familia TioAbuelo2 Manuel Contreras
        TioAbuelo2.agregarSubfamilia(new Familiar("Milton Contreras"));

        //Familia TiaAbuela3 Miriam Contreras
        TiaAbuela3.agregarSubfamilia(new Familiar("Jorge Caviedes Contreras"));
        TiaAbuela3.agregarSubfamilia(new Familiar("Hernan Caviedes Contreras"));
        TiaAbuela3.agregarSubfamilia(new Familiar("Adriana Caviedes Contreras"));

        System.out.println("Estructura Familiar");
        Bisabuelo.mostrar("  ");
    }
}