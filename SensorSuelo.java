import interfaces.Medible;
import interfaces.Registrable;

public class SensorSuelo extends Sensor implements Medible, Registrable {
    private String rangoMedicion;
    private double ultimaLectura;
    private String unidad;

    public SensorSuelo(String id, String nombre, String fabricante, double consumo, String ubicacion,
                       boolean activo, String rangoMedicion, String unidad) {
        super(id, nombre, fabricante, consumo, ubicacion, activo);
        this.rangoMedicion = rangoMedicion;
        this.unidad = unidad;
    }

    @Override
    public double medir() {
        this.ultimaLectura = Math.random() * 100; // Simulación
        return ultimaLectura;
    }

    @Override
    public void registrar() {
        System.out.println("[Registro] " + getNombre() + " registró lectura: " + ultimaLectura + " " + unidad);
    }

    @Override
    public String toString() {
        return super.toString() + " | Rango: " + rangoMedicion + " | Última lectura: " + ultimaLectura + " " + unidad;
    }
}
