import java.util.Scanner;

public class MainSistemaGestion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar Línea");
            System.out.println("2. Registrar Programa");
            System.out.println("3. Registrar Ambiente");
            System.out.println("4. Registrar Instructor");
            System.out.println("5. Registrar Aprendiz");
            System.out.println("6. Mostrar Líneas");
            System.out.println("7. Mostrar Programas");
            System.out.println("8. Mostrar Ambientes");
            System.out.println("9. Mostrar Instructores");
            System.out.println("10. Mostrar Aprendices");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre de la línea: ");
                    String linea = sc.nextLine();
                    LineaManager.ingresarLinea(linea);
                    break;
                case 2:
                    System.out.print("Ingrese nombre del programa: ");
                    String programa = sc.nextLine();
                    LineaManager.ingresarPrograma(programa);
                    break;
                case 3:
                    System.out.print("Ingrese nombre del ambiente: ");
                    String ambiente = sc.nextLine();
                    System.out.print("¿Es especializado? (true/false): ");
                    boolean especializado = sc.nextBoolean();
                    sc.nextLine();
                    AmbienteManager.registrarAmbiente(ambiente, especializado);
                    break;
                case 4:
                    System.out.print("Ingrese nombre del instructor: ");
                    String instructor = sc.nextLine();
                    InstructorManager.registrarInstructor(instructor);
                    break;
                case 5:
                    System.out.print("Ingrese nombre del aprendiz: ");
                    String aprendiz = sc.nextLine();
                    AprendizManager.registrarAprendiz(aprendiz);
                    break;
                case 6:
                    LineaManager.mostrarLineas();
                    break;
                case 7:
                    LineaManager.mostrarProgramas();
                    break;
                case 8:
                    AmbienteManager.mostrarAmbientes();
                    break;
                case 9:
                    InstructorManager.mostrarInstructores();
                    break;
                case 10:
                    AprendizManager.mostrarAprendices();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}