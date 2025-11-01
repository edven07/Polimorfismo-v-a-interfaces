public abstract class Equipo implements Comparable<Equipo> {
    private String id;
    private String nombre;
    private String fabricante;
    private double consumoWatts;
    private String ubicacion;
    private boolean activo;

    public Equipo(String id, String nombre, String fabricante, double consumoWatts, String ubicacion, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoWatts = consumoWatts;
        this.ubicacion = ubicacion;
        this.activo = activo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoWatts() { return consumoWatts; }
    public String getUbicacion() { return ubicacion; }
    public boolean isActivo() { return activo; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setConsumoWatts(double consumoWatts) { this.consumoWatts = consumoWatts; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public int compareTo(Equipo otro) {
        return Double.compare(this.consumoWatts, otro.consumoWatts);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %.2fW - Ubicación: %s - Activo: %s",
                nombre, id, consumoWatts, ubicacion, activo ? "Sí" : "No");
    }
}
