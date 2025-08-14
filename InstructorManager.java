public class InstructorManager {
    public static void registrarInstructor(String nombre) {
        DatosGlobales.instructores.add(nombre);
        System.out.println("Instructor registrado correctamente.");
    }

    public static void mostrarInstructores() {
        System.out.println("Instructores registrados:");
        for (String instructor : DatosGlobales.instructores) {
            System.out.println("- " + instructor);
        }
    }
}