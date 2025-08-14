public class AprendizManager {
    public static void registrarAprendiz(String nombre) {
        DatosGlobales.aprendices.add(nombre);
        System.out.println("Aprendiz registrado correctamente.");
    }

    public static void mostrarAprendices() {
        System.out.println("Aprendices registrados:");
        for (String aprendiz : DatosGlobales.aprendices) {
            System.out.println("- " + aprendiz);
        }
    }
}