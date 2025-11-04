import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Catalogo {
    private List<Dispositivo> catalogo = new ArrayList<>();

    public void init() {
        catalogo.add(new SensorSuelo(1, "Soil-01", "AgroSense", 1.5, 32.0, 6.5));
        catalogo.add(new SensorSuelo(2, "Soil-02", "AgroSense", 1.6, 28.0, 6.8));
        catalogo.add(new EstacionMeteo(3, "Meteo-Norte", "Skymet", 4.0, 22.5, 3.2));
        catalogo.add(new EstacionMeteo(4, "Meteo-Sur", "Skymet", 4.2, 25.1, 2.8));
        catalogo.add(new ValvulaRiego(5, "Valvula-A", "Irriga", 0.5, false));
        catalogo.add(new ValvulaRiego(6, "Valvula-B", "Irriga", 0.5, true));
        catalogo.add(new DroneRiego(7, "Drone-Alpha", "AeroAg", 120.0, 85.0));
        catalogo.add(new DroneRiego(8, "Drone-Beta", "AeroAg", 120.0, 60.0));
        catalogo.add(new CamaraMultiespectral(9, "Cam-Multi-1", "OptiCrop", 10.0));
        catalogo.add(new CamaraMultiespectral(10, "Cam-Multi-2", "OptiCrop", 11.0));
    }

    public List<Dispositivo> listar() {
        return catalogo;
    }

    public Dispositivo buscar(int id) {
        for (Dispositivo d : catalogo) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public Dispositivo buscar(String nombre) {
        for (Dispositivo d : catalogo) {
            if (d.getNombre().equalsIgnoreCase(nombre)) {
                return d;
            }
        }
        return null;
    }

    public List<Dispositivo> ordenarPorConsumoAsc() {
        List<Dispositivo> ordenada = new ArrayList<>(catalogo);
        Collections.sort(ordenada);
        return ordenada;
    }
}