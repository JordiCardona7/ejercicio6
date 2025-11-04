import java.util.ArrayList;
import java.util.List;

public class ValvulaRiego extends Dispositivo implements iAccionable, iRegistrable {
    private boolean abierta;
    private final List<String> bitacora = new ArrayList<>();

    public ValvulaRiego(int id, String nombre, String fabricante, double consumoW, boolean abierta) {
        super(id, nombre, fabricante, consumoW);
        this.abierta = abierta;
    }

    @Override
    public String ejecutarAccion(String accion) {
        if (accion.equalsIgnoreCase("abrir")) {
            abierta = true;
            bitacora.add("Válvula abierta.");
            return "Válvula abierta.";
        } else if (accion.equalsIgnoreCase("cerrar")) {
            abierta = false;
            bitacora.add("Válvula cerrada.");
            return "Válvula cerrada.";
        } else {
            return "Acción inválida.";
        }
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