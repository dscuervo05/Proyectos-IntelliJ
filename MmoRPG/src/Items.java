public interface Items {

    String TipodeItem();

    abstract class  Item implements Items {

        static double Fuerza;
        static double Agilidad;
        static double Defenza;

        public static double getFuerza() {
            return Fuerza;
        }

        public static void setFuerza(double fuerza) {
            Fuerza = fuerza;
        }

        public static double getAgilidad() {
            return Agilidad;
        }

        public static void setAgilidad(double agilidad) {
            Agilidad = agilidad;
        }

        public static double getDefenza() {
            return Defenza;
        }

        public static void setDefenza(double defenza) {
            Defenza = defenza;
        }

        public String TipodeItem() {
            return "Items";
        }
        static class Espada extends Item implements Items {

            static double Fuerza;
            static double Agilidad;
            static double Defenza;

            public Espada( double Fuerza, double Agilidad, double Defenza) {
                Fuerza +=15;
                Agilidad = Agilidad;
                Defenza += 5;
            }
            @Override
            public String TipodeItem() {
                return "Espada";
            }
        }
        static class Escudo extends Item implements Items {

            static double Fuerza;
            static double Agilidad;
            static double Defenza;

            public Escudo( double Fuerza, double Agilidad, double Defenza) {
                Fuerza +=5;
                Agilidad = Agilidad;
                Defenza += 15;
            }
            @Override
            public String TipodeItem() {
                return "Escudo";
            }
        }
        static class sombrero extends Item implements Items {

            static double Fuerza;
            static double Agilidad;
            static double Defenza;

            public sombrero( double Fuerza, double Agilidad, double Defenza) {
                Fuerza +=5;
                Agilidad = 15;
                Defenza += Defenza;
            }
            @Override
            public String TipodeItem() {
                return "sombrero";
            }
        }
        static class Capa extends Item implements Items {

            static double Fuerza;
            static double Agilidad;
            static double Defenza;

            public Capa( double Fuerza, double Agilidad, double Defenza) {
                this.Fuerza +=5;
                this.Agilidad = 10;
                this.Defenza += 5;
            }
            @Override
            public String TipodeItem() {
                return "Capa";
            }
        }

    }
}
