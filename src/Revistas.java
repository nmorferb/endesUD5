public class Revistas extends Material{
    private int numEdicion;
    private String periodicidad;

    public Revistas(int codigo, String titulo, String anio_Publicacion, String estado, int numEdicion, String periodicidad) {
        super(codigo, titulo, anio_Publicacion, estado);
        this.numEdicion = numEdicion;
        this.periodicidad = periodicidad;
    }

    public int getNumEdicion() {
        return numEdicion;
    }

    public void setNumEdicion(int numEdicion) {
        this.numEdicion = numEdicion;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }
}
