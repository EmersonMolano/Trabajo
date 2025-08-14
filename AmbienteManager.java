public class AmbienteManager {
    public static void registrarAmbiente(String ambiente, boolean especializado) {
        DatosGlobales.ambientes.add(ambiente);
        DatosGlobales.ambientesEspecializados.add(especializado);
        System.out.println("Ambiente registrado correctamente.");
    }

    public static void mostrarAmbientes() {
        System.out.println("Ambientes registrados:");
        for (int i = 0; i < DatosGlobales.ambientes.size(); i++) {
            String tipo = DatosGlobales.ambientesEspecializados.get(i) ? "Especializado" : "General";
            System.out.println("- " + DatosGlobales.ambientes.get(i) + " (" + tipo + ")");
        }
    }
}