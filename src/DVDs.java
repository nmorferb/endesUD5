public class DVDs extends Material{
    private int duracion;
    private String genero;

    public DVDs(int codigo, String titulo, String anio_Publicacion, String estado, int duracion, String genero) {
        super(codigo, titulo, anio_Publicacion, estado);
        this.duracion = duracion;
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
