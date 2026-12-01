public class Predio {

    private String npn;
    private String municipio;
    private String direccion;
    private String ficha;

    public Predio(
            String npn,
            String municipio,
            String direccion,
            String ficha) {

        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.ficha = ficha;
    }

    public String getNpn() {
        return npn;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getFicha() {
        return ficha;
    }

    public String getValorPorCampo(int campo) {

        switch (campo) {

            case 1:
                return npn;

            case 2:
                return municipio;

            case 3:
                return direccion;

            case 4:
                return ficha;

            default:
                return "";
        }
    }

    @Override
    public String toString() {

        return "NPN: " + npn
                + "\nMunicipio: " + municipio
                + "\nDireccion: " + direccion
                + "\nFicha: " + ficha;
    }
}