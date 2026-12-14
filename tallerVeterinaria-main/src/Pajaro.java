public class Pajaro extends Mascota {

    private double masaEnGramos;

    public Pajaro(String nombreMascota, int anios, String responsable, double masaEnGramos) {
        super(nombreMascota, anios, responsable);
        this.masaEnGramos = masaEnGramos;
    }

    @Override
    public double obtenerTarifaAtencion() {
        return 28000 + 100 * masaEnGramos;
    }
}
