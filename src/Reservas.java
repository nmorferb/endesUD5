public class Reservas {
    private String fechaRealizada;
    private String fechaActiva;

    public Reservas(String fechaRealizada, String fechaActiva) {
        this.fechaRealizada = fechaRealizada;
        this.fechaActiva = fechaActiva;
    }

    public String getFechaRealizada() {
        return fechaRealizada;
    }

    public void setFechaRealizada(String fechaRealizada) {
        this.fechaRealizada = fechaRealizada;
    }

    public String getFechaActiva() {
        return fechaActiva;
    }

    public void setFechaActiva(String fechaActiva) {
        this.fechaActiva = fechaActiva;
    }
}
