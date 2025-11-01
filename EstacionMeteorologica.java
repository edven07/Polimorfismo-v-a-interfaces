import interfaces.Medible;
import interfaces.Registrable;

public class EstacionMeteorologica extends Sensor implements Medible, Registrable {
    private double ultimaTemperatura;
    private double ultimaHumedad;

    public EstacionMeteorologica(String id, String nombre, String fabricante, double consumo, String ubicacion, boolean activo) {
        super(id, nombre, fabricante, consumo, ubicacion, activo);
    }

    @Override
    public double medir() {
        ultimaTemperatura = 15 + Math.random() * 10;
        ultimaHumedad = 40 + Math.random() * 30;
        return ultimaTemperatura;
    }

    @Override
    public void registrar() {
        System.out.println("[Registro] " + getNombre() + " registró T=" + ultimaTemperatura + "°C, H=" + ultimaHumedad + "%");
    }

    @Override
    public String toString() {
        return super.toString() + " | T=" + ultimaTemperatura + "°C | H=" + ultimaHumedad + "%";
    }
}
