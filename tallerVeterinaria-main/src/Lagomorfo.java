public class Lagomorfo extends Mascota {

    public Lagomorfo(String nombreMascota, int anios, String responsable) {
        super(nombreMascota, anios, responsable);
    }

    @Override
    public double obtenerTarifaAtencion() {
        return 35000;
    }
}
