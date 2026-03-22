import java.util.*;



public interface Personaje {
    String TipoDePersonaje();

    class Estadisticas{
        static int fuerza = 10;
        static int Agilidad = 10;
        static int Defesa = 10;
    }

    abstract class PersonajeRoll implements Personaje {
        private String NombrePersonaje;
        private int Id_Personaje;
        static int Nivel_Personaje;


        private int MundoOscuro = 6;
        private int MundoFuego = 5;

        public String getNombrePersonaje() {
            return NombrePersonaje;
        }

        public void setNombrePersonaje(String nombrePersonaje) {
            NombrePersonaje = nombrePersonaje;
        }

        public double getId_Personaje(int mundoFuego) {
            return Id_Personaje;
        }

        public void setId_Personaje(int id_Personaje) {
            Id_Personaje = id_Personaje;
        }

        public int getNivel_Personaje() {
            return Nivel_Personaje;
        }

        public void setNivel_Personaje(int nivel_Personaje) {
            Nivel_Personaje = nivel_Personaje;
        }

        public static int getEstadisticas() {
            return Estadisticas;
        }

        public static void setEstadisticas(int estadisticas) {
            Estadisticas = estadisticas;
        }

        public String TipoDePersonaje() {
            return "Personaje";
        }

        static class Guerrero extends PersonajeRoll implements Personaje {
            private int fuerza;
            private int Agilidad;
            private int Defesa;

            public Guerrero(String NombrePersonaje, int Fuerza, int Agilidad, int Defesa, int Nivel_Personaje, int Id_Personaje) {
                Scanner sc = new Scanner(System.in);
                this.setNombrePersonaje(NombrePersonaje);
                this.getNivel_Personaje();
                this.Nivel_Personaje += 1;
                this.fuerza += 5;
                this.Agilidad = Agilidad;
                this.Defesa += 5;
                this.setId_Personaje(Id_Personaje);

                System.out.println("Ingrese el Nombre del personaje");
                this.setNombrePersonaje(sc.next());
                System.out.println("Ingrese Id del personaje");
                this.setId_Personaje(sc.nextInt());
            }

            public Guerrero() {

            }

            @Override
            public String TipoDePersonaje() {
                return "Guerrero";
            }
        }

        static class Mago extends PersonajeRoll implements Personaje {
            private int fuerza;
            private int Agilidad;
            private int Defesa;

            public Mago(String NombrePersonaje, int Fuerza, int Agilidad, int Defesa, int Nivel_Personaje, int Id_Personaje) {
                Scanner sc = new Scanner(System.in);
                this.setNombrePersonaje(NombrePersonaje);
                this.Nivel_Personaje += 1;
                this.fuerza = Fuerza;
                this.Agilidad += 5;
                this.Defesa += 5;
                this.setId_Personaje(Id_Personaje);

                System.out.println("Ingrese el Nombre del personaje");
                this.setNombrePersonaje(sc.next());
                System.out.println("Ingrese Id del personaje");
                this.setId_Personaje(sc.nextInt());
            }

            public Mago() {

            }

            @Override
            public String TipoDePersonaje() {
                return "Mago";
            }
        }

        static class Elfo extends PersonajeRoll implements Personaje {
            private int fuerza;
            private int Agilidad;
            private int Defesa;

            public Elfo(String NombrePersonaje, int Fuerza, int Agilidad, int Defesa, int Nivel_Personaje) {
                Scanner sc = new Scanner(System.in);
                this.setNombrePersonaje(NombrePersonaje);
                this.Nivel_Personaje += 1;
                this.fuerza += 5;
                this.Agilidad += 5;
                this.Defesa = Defesa;
                this.setId_Personaje(Nivel_Personaje);

                System.out.println("Ingrese el Nombre del personaje");
                this.setNombrePersonaje(sc.next());
                System.out.println("Ingrese Id del personaje");
                this.setId_Personaje(sc.nextInt());
            }

            public Elfo() {

            }

            @Override
            public String TipoDePersonaje() {
                return "Elfo";
            }
        }

        class troll extends PersonajeRoll implements Personaje {
            private int fuerza;
            private int Agilidad;
            private int Defesa;

            public troll(String NombrePersonaje, int Fuerza, int Agilidad, int Defesa, int MundoOscuro) {
                this.setNombrePersonaje(NombrePersonaje);
                this.Agilidad = Agilidad;
                this.Defesa = Defesa;
                this.fuerza = Fuerza;
                this.setId_Personaje(MundoOscuro);
            }

            @Override
            public String TipoDePersonaje() {
                return "troll";
            }
        }

        class Duende extends PersonajeRoll implements Personaje {
            private int fuerza;
            private int Agilidad;
            private int Defesa;

            public Duende(String NombrePersonaje, int Fuerza, int Agilidad, int Defesa, int MundoFuego) {
                this.setNombrePersonaje(NombrePersonaje);
                this.Agilidad = Agilidad;
                this.Defesa = Defesa;
                this.fuerza = Fuerza;
                this.getId_Personaje(MundoFuego);
            }

            @Override
            public String TipoDePersonaje() {
                return "Duende";
            }
        }

        abstract class Heroe {
            private String NombrePersonaje;
            private int Fuerza;
            private int Agilidad;
            private int Defesa;

            public Heroe(String NombrePersonaje, int Fuerza, int Agilidad, int Defesa) {
                this.NombrePersonaje = NombrePersonaje;
                this.Agilidad = Agilidad;
                this.Defesa = Defesa;
                this.Fuerza = Fuerza;
            }

            public abstract String TipoDePersonaje();

            public void EquiparItem() {
                this.Fuerza += Items.Item.getFuerza();
                this.Agilidad += Items.Item.getAgilidad();
                this.Defesa += Items.Item.getDefenza();
            }
        }
    }
}
