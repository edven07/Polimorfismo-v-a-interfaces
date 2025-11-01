import interfaces.Accionable;
import interfaces.Registrable;

public class ValvulaRiego extends Actuador implements Accionable, Registrable {
    private boolean estado;

    public ValvulaRiego(String id, String nombre, String fabricante, double consumo, String ubicacion, boolean activo) {
        super(id, nombre, fabricante, consumo, ubicacion, activo);
        this.estado = false;
    }

    @Override
    public void ejecutarAccion(String accion) {
        if ("abrir".equalsIgnoreCase(accion)) {
            estado = true;
        } else if ("cerrar".equalsIgnoreCase(accion)) {
            estado = false;
        }
    }

    @Override
    public void registrar() {
        System.out.println("[Registro] " + getNombre() + " está " + (estado ? "ABIERTO" : "CERRADO"));
    }

    @Override
    public String toString() {
        return super.toString() + " | Estado: " + (estado ? "Abierta" : "Cerrada");
    }
}
