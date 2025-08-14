public class LineaManager {
    public static void ingresarLinea(String linea) {
        DatosGlobales.lineas.add(linea);
        System.out.println("Línea registrada correctamente.");
    }

    public static void ingresarPrograma(String programa) {
        DatosGlobales.programas.add(programa);
        System.out.println("Programa de formación registrado correctamente.");
    }

    public static void mostrarLineas() {
        System.out.println("Líneas registradas:");
        for (String linea : DatosGlobales.lineas) {
            System.out.println("- " + linea);
        }
    }

    public static void mostrarProgramas() {
        System.out.println("Programas registrados:");
        for (String programa : DatosGlobales.programas) {
            System.out.println("- " + programa);
        }
    }

    public static boolean validarProgramaEnLinea(String programa) {
        return DatosGlobales.programas.contains(programa);
    }

    public static boolean validarUnaSolaLinea(String linea) {
        return DatosGlobales.lineas.contains(linea);
    }
}