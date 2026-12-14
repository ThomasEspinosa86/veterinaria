public class Canino extends Mascota implements Inmunizable, Protegible {

    private String tipoRaza;
    private int totalInmunizaciones = 0;

    public Canino(String nombreMascota, int anios, String responsable, String tipoRaza) {
        super(nombreMascota, anios, responsable);
        this.tipoRaza = tipoRaza;
    }

    @Override
    public double obtenerTarifaAtencion() {
        return 45000 + 3000 * anios;
    }

    @Override
    public void aplicarInmunizacion(String vacuna) {
        totalInmunizaciones++;
        System.out.println(nombreMascota + " recibió una dosis de " + vacuna);
    }

    @Override
    public int contarInmunizaciones() {
        return totalInmunizaciones;
    }

    @Override
    public double estimarCuotaAnual() {
        return 80000 * anios;
    }

    @Override
    public String consultarCodigoCobertura() {
        return "COB-CANINO-" + nombreMascota.toUpperCase();
    }
}
