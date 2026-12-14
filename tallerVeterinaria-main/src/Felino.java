public class Felino extends Mascota implements Inmunizable, Protegible {

    private boolean estaEsterilizado;
    private int totalInmunizaciones = 0;

    public Felino(String nombreMascota, int anios, String responsable, boolean estaEsterilizado) {
        super(nombreMascota, anios, responsable);
        this.estaEsterilizado = estaEsterilizado;
    }

    @Override
    public double obtenerTarifaAtencion() {
        return 38000;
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
        if (estaEsterilizado) {
            return 120000;
        }
        return 200000;
    }

    @Override
    public String consultarCodigoCobertura() {
        return "COB-FELINO-" + nombreMascota.toUpperCase();
    }
}
