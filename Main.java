import controlador.Catalogo;
import java.util.*;
import modelo.Equipo;

public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        catalogo.initCatalogo();

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SISTEMA AGRO-TECNOLÓGICO ===");
            System.out.println("1. Listar todos los equipos");
            System.out.println("2. Buscar equipo por ID");
            System.out.println("3. Buscar equipo por nombre");
            System.out.println("4. Ordenar catálogo por consumo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    catalogo.getEquipos().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Ingrese ID: ");
                    String id = sc.nextLine();
                    Equipo e = catalogo.buscarPorId(id);
                    System.out.println(e != null ? e : "No encontrado.");
                    break;
                case 3:
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    List<Equipo> resultados = catalogo.buscarPorNombre(nombre);
                    resultados.forEach(System.out::println);
                    break;
                case 4:
                    catalogo.ordenarPorConsumo();
                    System.out.println("Catálogo ordenado por consumo:");
                    catalogo.getEquipos().forEach(System.out::println);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
