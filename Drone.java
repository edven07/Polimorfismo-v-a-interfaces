import interfaces.Accionable;
import interfaces.Registrable;

public class Drone extends Actuador implements Accionable, Registrable {
    private double capacidadCarga;
    private String modoCaptura;
    private double bateria;

    public Drone(String id, String nombre, String fabricante, double consumo, String ubicacion,
                 boolean activo, double capacidadCarga, String modoCaptura) {
        super(id, nombre, fabricante, consumo, ubicacion, activo);
        this.capacidadCarga = capacidadCarga;
        this.modoCaptura = modoCaptura;
        this.bateria = 100;
    }

    @Override
    public void ejecutarAccion(String accion) {
        System.out.println("[Acción] " + getNombre() + " ejecuta: " + accion);
        bateria -= 5;
    }

    @Override
    public void registrar() {
        System.out.println("[Registro] " + getNombre() + " modo " + modoCaptura + " | batería: " + bateria + "%");
    }

    @Override
    public String toString() {
        return super.toString() + " | Carga: " + capacidadCarga + "kg | Modo: " + modoCaptura + " | Batería: " + bateria + "%";
    }
}
