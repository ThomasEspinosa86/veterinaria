public class Main {
    public static void main(String[] parametros) {

        Canino pacienteCanino = new Canino("Rocky", 4, "Carlos", "Labrador");
        Felino pacienteFelino = new Felino("Misu", 2, "Ana", true);
        Pajaro pacienteAlado = new Pajaro("Piolín", 1, "Sofía", 85);
        Lagomorfo pacienteOrejon = new Lagomorfo("Tambor", 2, "Luis");

        System.out.println("=== REGISTROS DE PACIENTES ===");
        Mascota[] pacientes = {pacienteCanino, pacienteFelino, pacienteAlado, pacienteOrejon};
        for (Mascota paciente : pacientes) {
            paciente.mostrarResumen();
        }

        System.out.println("=== REGISTRO DE INMUNIZACIONES ===");
        pacienteCanino.aplicarInmunizacion("Rabia");
        pacienteCanino.aplicarInmunizacion("Parvovirus");
        pacienteFelino.aplicarInmunizacion("Triple felina");
        System.out.println(pacienteCanino.nombreMascota + " tiene " + pacienteCanino.contarInmunizaciones() + " dosis registradas");
        System.out.println(pacienteFelino.nombreMascota + " tiene " + pacienteFelino.contarInmunizaciones() + " dosis registrada");

        System.out.println();
        System.out.println("=== COBERTURAS ANUALES ===");
        CentroVeterinario sede = new CentroVeterinario("VetCare", "Calle 72 # 45-10");
        Protegible[] elementosCubiertos = {pacienteCanino, pacienteFelino, sede};
        for (Protegible elemento : elementosCubiertos) {
            System.out.println(elemento.consultarCodigoCobertura() + " tiene un costo anual de $" + elemento.estimarCuotaAnual());
        }
    }
}
