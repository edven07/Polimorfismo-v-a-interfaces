import modelo.*;
import java.util.*;

public class Catalogo {
    private List<Equipo> equipos = new ArrayList<>();

    public void initCatalogo() {
        equipos.add(new SensorSuelo("S001", "Sensor Suelo 1", "AgroTech", 1.5, "Parcela A", true, "0-100%", "%"));
        equipos.add(new SensorSuelo("S002", "Sensor Suelo 2", "AgroTech", 1.8, "Parcela B", true, "0-100%", "%"));
        equipos.add(new EstacionMeteorologica("E001", "Estación Norte", "WeatherCo", 5.0, "Base", true));
        equipos.add(new EstacionMeteorologica("E002", "Estación Sur", "WeatherCo", 4.8, "Parcela C", true));
        equipos.add(new ValvulaRiego("V001", "Válvula 1", "IrrigaPro", 3.0, "Nodo 1", true));
        equipos.add(new ValvulaRiego("V002", "Válvula 2", "IrrigaPro", 3.1, "Nodo 2", true));
        equipos.add(new Drone("D001", "Drone Riego", "AeroFarm", 25.0, "Hangar", true, 5, "Riego"));
        equipos.add(new Drone("D002", "Drone Cámara", "SkyView", 28.0, "Hangar", true, 3, "Multiespectral"));
        equipos.add(new Drone("D003", "Drone Inspección", "AgroEye", 22.0, "Campo D", true, 2, "RGB"));
        equipos.add(new SensorSuelo("S003", "Sensor Suelo 3", "AgroTech", 1.6, "Parcela E", true, "0-100%", "%"));
    }

    public List<Equipo> getEquipos() {
        return equipos;
    }

    public Equipo buscarPorId(String id) {
        return equipos.stream().filter(e -> e.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public List<Equipo> buscarPorNombre(String nombre) {
        List<Equipo> resultados = new ArrayList<>();
        for (Equipo e : equipos) {
            if (e.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(e);
            }
        }
        return resultados;
    }

    public void ordenarPorConsumo() {
        Collections.sort(equipos);
    }
}
