import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Envio> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n1. Agregar envío");
            System.out.println("2. Eliminar envío");
            System.out.println("3. Listar envíos");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: agregar(); break;
                case 2: eliminar(); break;
                case 3: listar(); break;
            }

        } while (opcion != 0);
    }

    public static void agregar() {
        System.out.println("1. Terrestre  2. Aéreo  3. Marítimo");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Cliente: ");
        String cliente = sc.nextLine();

        System.out.print("Código: ");
        String codigo = sc.nextLine();

        System.out.print("Peso: ");
        double peso = sc.nextDouble();

        System.out.print("Distancia: ");
        double distancia = sc.nextDouble();

        Envio envio = null;

        switch (tipo) {
            case 1:
                envio = new Terrestre(cliente, codigo, peso, distancia);
                break;
            case 2:
                envio = new Aereo(cliente, codigo, peso, distancia);
                break;
            case 3:
                envio = new Maritimo(cliente, codigo, peso, distancia);
                break;
        }

        lista.add(envio);
        System.out.println("Envío agregado");
    }

    public static void eliminar() {
        System.out.print("Ingrese código a eliminar: ");
        String codigo = sc.next();

        lista.removeIf(e -> e.getCodigo().equals(codigo));
        System.out.println("Envío eliminado");
    }

    public static void listar() {
        for (Envio e : lista) {
            System.out.println(e);
        }
    }
}
