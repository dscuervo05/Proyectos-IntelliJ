import java.util.*;

public class Main {

    ArrayList<String> lista= new ArrayList<>();

    public void Agregar(){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Ingrese el producto a agregar");
        String product = sc.nextLine();
        lista.add(product);
        System.out.println("Producto agregado exitosamente");
    }

    public void Eliminar(){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Ingrese el producto a eliminar");
        String product = sc.nextLine();

        if(lista.remove(product)){
            System.out.println("Producto eliminado exitosamente");
        }else {
            System.out.println("Producto no encontrado");
        }
    }

    public void Mostrar(){
        System.out.println("Lista de productos");
        if(lista.isEmpty()){
            System.out.println("Lista sin productos");
        }else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i+1)+ " - " +lista.get(i));
            }
        }
    }

    public void Buscar(){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Ingrese el producto a buscar");
        String product = sc.nextLine();
        if(lista.contains(product)){
            System.out.println("Producto buscado exitosamente");
            System.out.println("Producto : " +lista.get(lista.indexOf(product)));
        }else  {
            System.out.println("Producto no encontrado");
        }
    }

    public static void main(String[] args) {

        Main productos = new Main();
        Scanner sc = new Scanner(System.in);
        int n;
        String opcion;

        do {
            System.out.println("\n --- Menu ---");
            System.out.println("------------------");
            System.out.println("Elija una opcion : ");
            System.out.println("\n1. Agregar" + "\n2. Mostrar" + "\n3. Eliminar" + "\n4. Buscar" + "\n5. Salir");
            System.out.println("----------");
            n = sc.nextInt();
            switch (n) {
                case 1->{
                    productos.Agregar();
                }
                case 2->{
                    productos.Mostrar();
                }
                case 3->{
                    productos.Eliminar();
                }
                case 4->{
                    productos.Buscar();
                }
                case 5->{
                    System.out.println("Salir");
                }
                default -> {
                    System.out.println("Opcion no valida");
                }
            }
            if (n!=5){
                System.out.println("\nDesea realizar otra opcion? (s/n)");
                opcion = sc.next();
            }
            else{
                opcion = "n";
            }
        }while(opcion.equalsIgnoreCase("s"));
        System.out.println("programa finalizado");
    }
}