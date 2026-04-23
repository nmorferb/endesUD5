public class Socio {
    private int numIdentificativo;
    private String nombre;
    private String DNI;
    private String direccion;
    private String telefono;

    public Socio(int numIdentificativo, String nombre, String DNI, String direccion, String telefono) {
        this.numIdentificativo = numIdentificativo;
        this.nombre = nombre;
        this.DNI = DNI;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public int getNumIdentificativo() {
        return numIdentificativo;
    }

    public void setNumIdentificativo(int numIdentificativo) {
        this.numIdentificativo = numIdentificativo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
