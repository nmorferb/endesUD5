public class Material {
    private int Codigo;
    private String titulo;
    private String anioPublicacion;
    private String estado;

    public Material(int codigo, String titulo, String anio_Publicacion, String estado) {
        Codigo = codigo;
        this.titulo = titulo;
        this.anioPublicacion = anio_Publicacion;
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(String anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getCodigo() {
        return Codigo;
    }

    public void setCodigo(int codigo) {
        Codigo = codigo;
    }
}
