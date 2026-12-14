public class CentroVeterinario implements Protegible {

    private String razonSocial;
    private String ubicacion;

    public CentroVeterinario(String razonSocial, String ubicacion) {
        this.razonSocial = razonSocial;
        this.ubicacion = ubicacion;
    }

    @Override
    public double estimarCuotaAnual() {
        return 5000000;
    }

    @Override
    public String consultarCodigoCobertura() {
        return "COB-CENTRO-" + razonSocial.toUpperCase();
    }
}
