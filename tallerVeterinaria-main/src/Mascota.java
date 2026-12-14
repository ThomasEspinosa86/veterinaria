public abstract class Mascota {

    protected String nombreMascota;
    protected int anios;
    protected String responsable;

    public Mascota(String nombreMascota, int anios, String responsable) {
        this.nombreMascota = nombreMascota;
        this.anios = anios;
        this.responsable = responsable;
    }

    public abstract double obtenerTarifaAtencion();

    public void mostrarResumen() {
        System.out.println("Paciente: " + nombreMascota);
        System.out.println("Antigüedad: " + anios + " años");
        System.out.println("Responsable: " + responsable);
        System.out.println("Valor de atención: $" + obtenerTarifaAtencion());
        System.out.println("============================");
    }
}
