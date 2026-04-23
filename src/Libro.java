public class Libro extends Material{
    private String autor;
    private String ISBN;
    private int numPaginas;

    public Libro(int codigo, String titulo, String anio_Publicacion, String estado, String autor, String ISBN, int numPaginas) {
        super(codigo, titulo, anio_Publicacion, estado);
        this.autor = autor;
        this.ISBN = ISBN;
        this.numPaginas = numPaginas;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }
}
