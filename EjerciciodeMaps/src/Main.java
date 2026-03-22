
import java.util.*;

public class Main {

    private Map<String,Integer> mapa;
    private Scanner scanner;

    public Main(){
        mapa = new HashMap<>();
        scanner = new Scanner(System.in);
        crearMap();
        mostrarMap();
    }
    public void crearMap(){

        System.out.println("Ingrese una Cadena");
        String Entrada = scanner.nextLine();
        StringTokenizer token = new StringTokenizer(Entrada);

        while(token.hasMoreTokens()){
            String palabra = token.nextToken().toLowerCase();
            if (mapa.containsKey(palabra)){
                int cuenta =  mapa.get(palabra);
                mapa.put(palabra,cuenta+1);
            }else {
                mapa.put(palabra,1);
            }
        }

    }

    private void mostrarMap(){

        Set<String>claves = mapa.keySet();
        TreeSet<String>clavesOrdenadas = new TreeSet<>(claves);
        System.out.println("El mapa contiene:\\nClave\\t\\tValor\"");

        for (String clave : clavesOrdenadas){
            System.out.println("%-10s%10s\n"+clave+mapa.get(clave));
        }
        System.out.println("\\nsize:%d\\nisEmpty:%b\\n"+mapa.size()+mapa.isEmpty());
    }

    public static void main(String args[]) {
        new Main();
    }
}