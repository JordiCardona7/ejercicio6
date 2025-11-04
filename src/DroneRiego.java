import java.util.ArrayList;
import java.util.List;

public class DroneRiego extends Dispositivo implements iMedible, iAccionable, iRegistrable {
    private double bateria;
    private final List<String> bitacora = new ArrayList<>();

    public DroneRiego(int id, String nombre, String fabricante, double consumoW, double bateria) {
        super(id, nombre, fabricante, consumoW);
        this.bateria = bateria;
    }

    @Override
    public String medir() {
        return "Batería: " + bateria + "%";
    }

    @Override
    public String ejecutarAccion(String accion) {
        String resultado;
        if (accion.equalsIgnoreCase("rociar")) {
            resultado = "El dron rego";
        } else if (accion.equalsIgnoreCase("capturar")) {
            resultado = "El dron tomó una foto aerea.";
        } else {
            resultado = "Acción desconocida.";
        }
        bitacora.add(resultado);
        return resultado;
    }

    @Override
    public void registrarEvento(String evento) {
        bitacora.add(evento);
    }

    @Override
    public List<String> obtenerBitacora() {
        return bitacora;
    }
}